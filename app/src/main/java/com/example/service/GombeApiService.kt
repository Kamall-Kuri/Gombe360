package com.example.service

import com.example.model.*
import kotlinx.coroutines.delay

object GombeApiService {

    // Simulates REST APIs delay
    private const val API_DELAY = 600L

    val categories = listOf(
        Category("p1", "Agriculture", "product"),
        Category("p2", "Fashion & Wear", "product"),
        Category("p3", "Electronics", "product"),
        Category("p4", "Food & Groceries", "product"),
        Category("p5", "Home & Living", "product"),

        Category("w1", "Tailoring", "worker"),
        Category("w2", "Carpentry", "worker"),
        Category("w3", "Auto Mechanic", "worker"),
        Category("w4", "Web Dev", "worker"),
        Category("w5", "Plumbing", "worker"),

        Category("pl1", "Sights & Landmarks", "place"),
        Category("pl2", "Hotels", "place"),
        Category("pl3", "Restaurants", "place"),
        Category("pl4", "Parks & Recreation", "place")
    )

    val products = listOf(
        Product(
            id = "prod_1",
            name = "Fresh Gombe Tomatoes (Basket)",
            price = 4500.0,
            description = "Direct from Dadin Kowa farms. Freshly harvested, high quality, and well packaged. Best price in Gombe.",
            shopId = "shop_1",
            shopName = "Alhaji Bello Agro-Store",
            rating = 4.8,
            isVerified = true,
            imageUrl = "https://images.unsplash.com/photo-1592924357228-91a4daadcfea?w=500&auto=format&fit=crop&q=60",
            category = "Agriculture"
        ),
        Product(
            id = "prod_2",
            name = "Handmade Gombe Senator Attire",
            price = 18000.0,
            description = "Finely stitched traditional Senator outfit made with premium cotton fabric. Elegant look for weddings and special occasions.",
            shopId = "shop_2",
            shopName = "Gombe Threads & Tailors",
            rating = 4.9,
            isVerified = true,
            imageUrl = "https://images.unsplash.com/photo-1597983073493-88cd35cf93b0?w=500&auto=format&fit=crop&q=60",
            category = "Fashion & Wear"
        ),
        Product(
            id = "prod_3",
            name = "Organic Honey (750ml)",
            price = 3500.0,
            description = "100% pure wild forest honey sourced locally from the hills of Billiri. No additives, purely organic.",
            shopId = "shop_1",
            shopName = "Alhaji Bello Agro-Store",
            rating = 4.7,
            isVerified = false,
            imageUrl = "https://images.unsplash.com/photo-1587049352846-4a222e784d38?w=500&auto=format&fit=crop&q=60",
            category = "Food & Groceries"
        ),
        Product(
            id = "prod_4",
            name = "Infinix Hot 40 Pro (256GB)",
            price = 195000.0,
            description = "Brand new Infinix Hot 40 Pro, global version with 8GB RAM, 256GB Storage. Available at the best rate in Gombe Old Market.",
            shopId = "shop_3",
            shopName = "Bima Digital & Phones",
            rating = 4.6,
            isVerified = true,
            imageUrl = "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=500&auto=format&fit=crop&q=60",
            category = "Electronics"
        ),
        Product(
            id = "prod_5",
            name = "Local Gombe Leather Sandals",
            price = 5500.0,
            description = "Genuine hand-crafted northern leather sandals. Extremely durable, comfortable, and styled traditionally.",
            shopId = "shop_2",
            shopName = "Gombe Threads & Tailors",
            rating = 4.5,
            isVerified = true,
            imageUrl = "https://images.unsplash.com/photo-1543163521-1bf539c55dd2?w=500&auto=format&fit=crop&q=60",
            category = "Fashion & Wear"
        ),
        Product(
            id = "prod_6",
            name = "Fresh Dadin Kowa Fish (Smoked)",
            price = 6000.0,
            description = "Smoked Tilapia fish caught straight from Dadin Kowa Dam. Richly flavored, dried perfectly, and hygienic.",
            shopId = "shop_1",
            shopName = "Alhaji Bello Agro-Store",
            rating = 4.9,
            isVerified = true,
            imageUrl = "https://images.unsplash.com/photo-1534604973900-c43ab4c2e0ab?w=500&auto=format&fit=crop&q=60",
            category = "Food & Groceries"
        )
    )

    val shops = listOf(
        Shop(
            id = "shop_1",
            name = "Alhaji Bello Agro-Store",
            logoUrl = "https://images.unsplash.com/photo-1588964895597-cfccd6e2dbf9?w=150&auto=format&fit=crop&q=60",
            coverUrl = "https://images.unsplash.com/photo-1595974482597-4b8da8879bc5?w=500&auto=format&fit=crop&q=60",
            isVerified = true,
            productCount = 42,
            location = "Gombe Old Market, Gombe",
            description = "Your number one stop for fresh Gombe farm produce, grains, organic honey, and agro-allied supplies. Operating since 2012.",
            phone = "+2348030000001",
            whatsapp = "+2348030000001"
        ),
        Shop(
            id = "shop_2",
            name = "Gombe Threads & Tailors",
            logoUrl = "https://images.unsplash.com/photo-1520004434532-668416a08753?w=150&auto=format&fit=crop&q=60",
            coverUrl = "https://images.unsplash.com/photo-1441986300917-64674bd600d8?w=500&auto=format&fit=crop&q=60",
            isVerified = true,
            productCount = 18,
            location = "Biye Road, Gombe",
            description = "Bespoke tailoring, traditional northern Nigerian attires, and high-quality leather sandals made locally in Gombe State.",
            phone = "+2348030000002",
            whatsapp = "+2348030000002"
        ),
        Shop(
            id = "shop_3",
            name = "Bima Digital & Phones",
            logoUrl = "https://images.unsplash.com/photo-1562408590-e32931084e23?w=150&auto=format&fit=crop&q=60",
            coverUrl = "https://images.unsplash.com/photo-1468436139062-f60a71c5c892?w=500&auto=format&fit=crop&q=60",
            isVerified = false,
            productCount = 29,
            location = "Tashar Dukku Market, Gombe",
            description = "Get the latest smartphones, laptops, and digital accessories at unbeatable retail and wholesale prices in Gombe.",
            phone = "+2348030000003",
            whatsapp = "+2348030000003"
        )
    )

    val workers = listOf(
        Worker(
            id = "work_1",
            businessName = "Dan-Gombe Auto Repair",
            category = "Auto Mechanic",
            rating = 4.8,
            experienceYears = 8,
            startingPrice = 2500.0,
            isVerified = true,
            imageUrl = "https://images.unsplash.com/photo-1517524206127-48bbd363f3d7?w=500&auto=format&fit=crop&q=60",
            about = "Professional mechanical engineer specializing in Toyota, Honda, and Hyundai vehicle repairs. Quick diagnosis and reliable service.",
            services = listOf("Engine Overhaul", "Brake Pad Replacement", "Suspension Fixing", "General Diagnostics", "AC Servicing"),
            gallery = listOf(
                "https://images.unsplash.com/photo-1619642751034-765dfdf7c58e?w=300&auto=format&fit=crop&q=60",
                "https://images.unsplash.com/photo-1486006920555-c77dce18193b?w=300&auto=format&fit=crop&q=60"
            ),
            phone = "+2348030000004",
            whatsapp = "+2348030000004"
        ),
        Worker(
            id = "work_2",
            businessName = "Malam Ibrahim Bespoke Tailoring",
            category = "Tailoring",
            rating = 4.9,
            experienceYears = 15,
            startingPrice = 5000.0,
            isVerified = true,
            imageUrl = "https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=500&auto=format&fit=crop&q=60",
            about = "Specialist in native Hausa outfits, Babbar Riga, Kaftans, and Senator wear. Expert styling and on-time delivery guaranteed.",
            services = listOf("Babbar Riga", "Kaftan Tailoring", "Senator Suits", "Embroidery Designs", "Fitting & Alterations"),
            gallery = listOf(
                "https://images.unsplash.com/photo-1605518216938-7c31b7b14ad0?w=300&auto=format&fit=crop&q=60",
                "https://images.unsplash.com/photo-1551488831-00ddcb6c6bd3?w=300&auto=format&fit=crop&q=60"
            ),
            phone = "+2348030000005",
            whatsapp = "+2348030000005"
        ),
        Worker(
            id = "work_3",
            businessName = "Bello Wooden Crafts",
            category = "Carpentry",
            rating = 4.6,
            experienceYears = 5,
            startingPrice = 10000.0,
            isVerified = false,
            imageUrl = "https://images.unsplash.com/photo-1452421820264-97982c73f0d5?w=500&auto=format&fit=crop&q=60",
            about = "Crafting high-quality office tables, royal beds, modern kitchen cabinets, and wooden doors using mahogany and local timber.",
            services = listOf("Furniture Making", "Cabinet Installation", "Door Fixing", "Upholstery & Repairs", "Wood Polishing"),
            gallery = listOf(
                "https://images.unsplash.com/photo-1538688525198-9b88f6f53126?w=300&auto=format&fit=crop&q=60"
            ),
            phone = "+2348030000006",
            whatsapp = "+2348030000006"
        )
    )

    val places = listOf(
        Place(
            id = "place_1",
            name = "Emir of Gombe Palace",
            category = "Sights & Landmarks",
            rating = 4.9,
            location = "Gombe City Center",
            description = "The historic palace of the Emir of Gombe. A beautiful tourist center depicting northern Nigerian architecture, royal heritage, and Durbar traditions.",
            address = "Shehu Usman Road, Gombe Center",
            openingHours = "08:00 AM - 06:00 PM",
            imageUrl = "https://images.unsplash.com/photo-1590001155093-a3c66ab0c3ff?w=500&auto=format&fit=crop&q=60",
            gallery = listOf(
                "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=300&auto=format&fit=crop&q=60",
                "https://images.unsplash.com/photo-1513694203232-719a280e022f?w=300&auto=format&fit=crop&q=60"
            ),
            phone = "+2348030000007",
            whatsapp = "+2348030000007",
            mapCoordinates = "9.5074,11.1685"
        ),
        Place(
            id = "place_2",
            name = "Dadin Kowa Dam Resort",
            category = "Parks & Recreation",
            rating = 4.7,
            location = "Dadin Kowa, Yamaltu-Deba",
            description = "A massive and scenic dam supplying power and water. Features beautiful riverside banks, fish markets, and lush vegetation suitable for picnics and wildlife viewing.",
            address = "Dadin Kowa Town, Yamaltu-Deba LGA",
            openingHours = "24 Hours Open",
            imageUrl = "https://images.unsplash.com/photo-1501785888041-af3ef285b470?w=500&auto=format&fit=crop&q=60",
            gallery = listOf(
                "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?w=300&auto=format&fit=crop&q=60"
            ),
            phone = "+2348030000008",
            whatsapp = "+2348030000008",
            mapCoordinates = "10.3150,11.5167"
        ),
        Place(
            id = "place_3",
            name = "Gombe International Hotel",
            category = "Hotels",
            rating = 4.5,
            location = "Junction Road, Gombe",
            description = "One of the premium hotels in Gombe State. Offering luxurious suites, standard swimming pool, 24/7 power, and professional dining serving local and intercontinental dishes.",
            address = "10 Gombe Road, Gombe City",
            openingHours = "24 Hours Open",
            imageUrl = "https://images.unsplash.com/photo-1566073771259-6a8506099945?w=500&auto=format&fit=crop&q=60",
            gallery = listOf(
                "https://images.unsplash.com/photo-1582719508461-905c673771fd?w=300&auto=format&fit=crop&q=60"
            ),
            phone = "+2348030000009",
            whatsapp = "+2348030000009",
            mapCoordinates = "9.5122,11.1555"
        )
    )

    // REST API endpoints simulators

    suspend fun getHomeData(): HomeResponse {
        delay(API_DELAY)
        return HomeResponse(
            greeting = "Barka da Zuwa, Gombe!",
            featuredProducts = products.take(4),
            topShops = shops.take(3),
            popularWorkers = workers.take(3),
            popularPlaces = places.take(3)
        )
    }

    suspend fun getProducts(category: String? = null, query: String? = null): List<Product> {
        delay(API_DELAY)
        var list = products
        if (!category.isNullOrBlank()) {
            list = list.filter { it.category.equals(category, ignoreCase = true) }
        }
        if (!query.isNullOrBlank()) {
            list = list.filter { it.name.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true) }
        }
        return list
    }

    suspend fun getProductDetails(id: String): Product? {
        delay(API_DELAY)
        return products.find { it.id == id }
    }

    suspend fun getShops(query: String? = null): List<Shop> {
        delay(API_DELAY)
        var list = shops
        if (!query.isNullOrBlank()) {
            list = list.filter { it.name.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true) }
        }
        return list
    }

    suspend fun getShopDetails(id: String): Shop? {
        delay(API_DELAY)
        return shops.find { it.id == id }
    }

    suspend fun getShopProducts(shopId: String): List<Product> {
        delay(API_DELAY)
        return products.filter { it.shopId == shopId }
    }

    suspend fun getWorkers(category: String? = null, query: String? = null): List<Worker> {
        delay(API_DELAY)
        var list = workers
        if (!category.isNullOrBlank()) {
            list = list.filter { it.category.equals(category, ignoreCase = true) }
        }
        if (!query.isNullOrBlank()) {
            list = list.filter { it.businessName.contains(query, ignoreCase = true) || it.about.contains(query, ignoreCase = true) }
        }
        return list
    }

    suspend fun getWorkerDetails(id: String): Worker? {
        delay(API_DELAY)
        return workers.find { it.id == id }
    }

    suspend fun getPlaces(category: String? = null, query: String? = null): List<Place> {
        delay(API_DELAY)
        var list = places
        if (!category.isNullOrBlank()) {
            list = list.filter { it.category.equals(category, ignoreCase = true) }
        }
        if (!query.isNullOrBlank()) {
            list = list.filter { it.name.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true) }
        }
        return list
    }

    suspend fun getPlaceDetails(id: String): Place? {
        delay(API_DELAY)
        return places.find { it.id == id }
    }

    suspend fun performUniversalSearch(query: String): SearchResults {
        delay(API_DELAY)
        if (query.isBlank()) return SearchResults(emptyList(), emptyList(), emptyList(), emptyList())
        return SearchResults(
            products = products.filter { it.name.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true) },
            shops = shops.filter { it.name.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true) },
            workers = workers.filter { it.businessName.contains(query, ignoreCase = true) || it.about.contains(query, ignoreCase = true) },
            places = places.filter { it.name.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true) }
        )
    }
}

data class HomeResponse(
    val greeting: String,
    val featuredProducts: List<Product>,
    val topShops: List<Shop>,
    val popularWorkers: List<Worker>,
    val popularPlaces: List<Place>
)

data class SearchResults(
    val products: List<Product>,
    val shops: List<Shop>,
    val workers: List<Worker>,
    val places: List<Place>
)
