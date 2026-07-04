package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.*
import com.example.service.GombeApiService
import com.example.service.HomeResponse
import com.example.service.PreferencesManager
import com.example.service.SearchResults
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface UiState<out T> {
    object Loading : UiState<Nothing>
    data class Success<out T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

class GombeViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsManager = PreferencesManager(application)

    // Onboarding State
    private val _isOnboardingCompleted = MutableStateFlow(prefsManager.isOnboardingCompleted)
    val isOnboardingCompleted: StateFlow<Boolean> = _isOnboardingCompleted.asStateFlow()

    // Dark Mode State
    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    // Home Data State
    private val _homeState = MutableStateFlow<UiState<HomeResponse>>(UiState.Loading)
    val homeState: StateFlow<UiState<HomeResponse>> = _homeState.asStateFlow()

    // Products Screen State
    private val _productsState = MutableStateFlow<UiState<List<Product>>>(UiState.Loading)
    val productsState: StateFlow<UiState<List<Product>>> = _productsState.asStateFlow()
    val productCategories = GombeApiService.categories.filter { it.type == "product" }
    private val _selectedProductCategory = MutableStateFlow<String?>(null)
    val selectedProductCategory: StateFlow<String?> = _selectedProductCategory.asStateFlow()

    // Workers Screen State
    private val _workersState = MutableStateFlow<UiState<List<Worker>>>(UiState.Loading)
    val workersState: StateFlow<UiState<List<Worker>>> = _workersState.asStateFlow()
    val workerCategories = GombeApiService.categories.filter { it.type == "worker" }
    private val _selectedWorkerCategory = MutableStateFlow<String?>(null)
    val selectedWorkerCategory: StateFlow<String?> = _selectedWorkerCategory.asStateFlow()

    // Places Screen State
    private val _placesState = MutableStateFlow<UiState<List<Place>>>(UiState.Loading)
    val placesState: StateFlow<UiState<List<Place>>> = _placesState.asStateFlow()
    val placeCategories = GombeApiService.categories.filter { it.type == "place" }
    private val _selectedPlaceCategory = MutableStateFlow<String?>(null)
    val selectedPlaceCategory: StateFlow<String?> = _selectedPlaceCategory.asStateFlow()

    // Shops Screen State
    private val _shopsState = MutableStateFlow<UiState<List<Shop>>>(UiState.Loading)
    val shopsState: StateFlow<UiState<List<Shop>>> = _shopsState.asStateFlow()

    // Detail States
    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct: StateFlow<Product?> = _selectedProduct.asStateFlow()

    private val _selectedWorker = MutableStateFlow<Worker?>(null)
    val selectedWorker: StateFlow<Worker?> = _selectedWorker.asStateFlow()

    private val _selectedPlace = MutableStateFlow<Place?>(null)
    val selectedPlace: StateFlow<Place?> = _selectedPlace.asStateFlow()

    private val _selectedShop = MutableStateFlow<Shop?>(null)
    val selectedShop: StateFlow<Shop?> = _selectedShop.asStateFlow()
    private val _shopProducts = MutableStateFlow<List<Product>>(emptyList())
    val shopProducts: StateFlow<List<Product>> = _shopProducts.asStateFlow()

    // Search State
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    private val _searchResults = MutableStateFlow<UiState<SearchResults>>(UiState.Success(SearchResults(emptyList(), emptyList(), emptyList(), emptyList())))
    val searchResults: StateFlow<UiState<SearchResults>> = _searchResults.asStateFlow()

    // Favorites State
    private val _favorites = MutableStateFlow<Set<String>>(prefsManager.getFavorites())
    val favorites: StateFlow<Set<String>> = _favorites.asStateFlow()

    init {
        loadHomeData()
        loadProducts()
        loadWorkers()
        loadPlaces()
        loadShops()
    }

    fun toggleDarkTheme() {
        _isDarkTheme.value = !_isDarkTheme.value
    }

    fun completeOnboarding() {
        prefsManager.isOnboardingCompleted = true
        _isOnboardingCompleted.value = true
    }

    fun resetOnboarding() {
        prefsManager.isOnboardingCompleted = false
        _isOnboardingCompleted.value = false
    }

    fun toggleFavorite(id: String) {
        val isFav = prefsManager.toggleFavorite(id)
        _favorites.value = prefsManager.getFavorites()
    }

    // Loaders
    fun loadHomeData() {
        viewModelScope.launch {
            _homeState.value = UiState.Loading
            try {
                val data = GombeApiService.getHomeData()
                _homeState.value = UiState.Success(data)
            } catch (e: Exception) {
                _homeState.value = UiState.Error(e.localizedMessage ?: "Unknown error")
            }
        }
    }

    fun loadProducts(category: String? = _selectedProductCategory.value, query: String? = null) {
        viewModelScope.launch {
            _productsState.value = UiState.Loading
            try {
                val list = GombeApiService.getProducts(category, query)
                _productsState.value = UiState.Success(list)
            } catch (e: Exception) {
                _productsState.value = UiState.Error(e.localizedMessage ?: "Failed to load products")
            }
        }
    }

    fun selectProductCategory(category: String?) {
        _selectedProductCategory.value = category
        loadProducts(category = category)
    }

    fun loadWorkers(category: String? = _selectedWorkerCategory.value, query: String? = null) {
        viewModelScope.launch {
            _workersState.value = UiState.Loading
            try {
                val list = GombeApiService.getWorkers(category, query)
                _workersState.value = UiState.Success(list)
            } catch (e: Exception) {
                _workersState.value = UiState.Error(e.localizedMessage ?: "Failed to load workers")
            }
        }
    }

    fun selectWorkerCategory(category: String?) {
        _selectedWorkerCategory.value = category
        loadWorkers(category = category)
    }

    fun loadPlaces(category: String? = _selectedPlaceCategory.value, query: String? = null) {
        viewModelScope.launch {
            _placesState.value = UiState.Loading
            try {
                val list = GombeApiService.getPlaces(category, query)
                _placesState.value = UiState.Success(list)
            } catch (e: Exception) {
                _placesState.value = UiState.Error(e.localizedMessage ?: "Failed to load places")
            }
        }
    }

    fun selectPlaceCategory(category: String?) {
        _selectedPlaceCategory.value = category
        loadPlaces(category = category)
    }

    fun loadShops(query: String? = null) {
        viewModelScope.launch {
            _shopsState.value = UiState.Loading
            try {
                val list = GombeApiService.getShops(query)
                _shopsState.value = UiState.Success(list)
            } catch (e: Exception) {
                _shopsState.value = UiState.Error(e.localizedMessage ?: "Failed to load shops")
            }
        }
    }

    // Detail Selectors
    fun selectProduct(product: Product?) {
        _selectedProduct.value = product
    }

    fun selectWorker(worker: Worker?) {
        _selectedWorker.value = worker
    }

    fun selectPlace(place: Place?) {
        _selectedPlace.value = place
    }

    fun selectShop(shop: Shop?) {
        _selectedShop.value = shop
        if (shop != null) {
            viewModelScope.launch {
                val products = GombeApiService.getShopProducts(shop.id)
                _shopProducts.value = products
            }
        } else {
            _shopProducts.value = emptyList()
        }
    }

    // Search Actions
    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        viewModelScope.launch {
            if (query.isBlank()) {
                _searchResults.value = UiState.Success(SearchResults(emptyList(), emptyList(), emptyList(), emptyList()))
                return@launch
            }
            _searchResults.value = UiState.Loading
            try {
                val results = GombeApiService.performUniversalSearch(query)
                _searchResults.value = UiState.Success(results)
            } catch (e: Exception) {
                _searchResults.value = UiState.Error(e.localizedMessage ?: "Search failed")
            }
        }
    }
}
