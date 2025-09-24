package com.kgfriend.park_control.data

object SampleData {
    
    val tickets = listOf(
        Ticket("T001", "Movie Ticket - Avatar 3", 15.0, "Avatar 3: The Way of Water", "2024-01-15", "A12"),
        Ticket("T002", "Concert Ticket - Rock Festival", 75.0, "Summer Rock Festival", "2024-02-20", "VIP-001"),
        Ticket("T003", "Theater Ticket - Hamlet", 25.0, "Hamlet - Royal Theater", "2024-01-25", "B15"),
        Ticket("T004", "Sports Ticket - Football Match", 45.0, "City vs United", "2024-02-10", "S-45"),
    )
    
    val nannyServices = listOf(
        NannyService("N001", "Hourly Childcare", 20.0, "1 hour", "0-3 years"),
        NannyService("N002", "Half-Day Care", 80.0, "4 hours", "3-6 years"),
        NannyService("N003", "Full Day Care", 150.0, "8 hours", "0-12 years"),
        NannyService("N004", "Evening Babysitting", 25.0, "3 hours", "2-10 years"),
    )
    
    val subscriptions = listOf(
        Subscription("S001", "Monthly Gym Pass", 50.0, "1 month", listOf("Access to all equipment", "Group classes", "Locker room")),
        Subscription("S002", "Annual Premium", 500.0, "12 months", listOf("All gym access", "Personal trainer", "Nutrition plan", "Priority booking")),
        Subscription("S003", "Weekly Pool Pass", 25.0, "1 week", listOf("Pool access", "Swimming lessons", "Towel service")),
        Subscription("S004", "Student Discount Pass", 30.0, "1 month", listOf("Basic gym access", "Student ID required")),
    )
    
    val goods = listOf(
        Goods("G001", "Gym T-Shirt", 25.0, "M", "Blue", 50),
        Goods("G002", "Water Bottle", 15.0, "500ml", "Clear", 100),
        Goods("G003", "Yoga Mat", 35.0, "Standard", "Purple", 25),
        Goods("G004", "Protein Shake", 45.0, "1kg", "Vanilla", 30),
        Goods("G005", "Gym Shorts", 30.0, "L", "Black", 40),
        Goods("G006", "Towel", 20.0, "Large", "White", 60),
    )
    
    val additionalServices = listOf(
        AdditionalService("A001", "Personal Training Session", 60.0, "1-on-1 personal training with certified trainer"),
        AdditionalService("A002", "Nutrition Consultation", 40.0, "Professional nutrition advice and meal planning"),
        AdditionalService("A003", "Equipment Maintenance", 25.0, "Professional cleaning and maintenance of personal equipment"),
        AdditionalService("A004", "Locker Rental", 10.0, "Monthly locker rental with combination lock"),
    )
    
    fun getItemsByCategory(category: MenuCategory): List<MenuItem> {
        return when (category) {
            MenuCategory.TICKETS -> tickets
            MenuCategory.NANNY_SERVICES -> nannyServices
            MenuCategory.SUBSCRIPTIONS -> subscriptions
            MenuCategory.GOODS -> goods
            MenuCategory.ADDITIONAL_SERVICES -> additionalServices
            MenuCategory.WAREHOUSE -> goods // For demo, warehouse shows same as goods
            MenuCategory.ANALYTICS -> emptyList() // Analytics would show reports, not items
        }
    }
}
