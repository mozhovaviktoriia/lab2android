package com.example.lab2android

sealed interface ListItem {
    data class HeaderItem(val title: String) : ListItem
    data class ServiceItem(val service: Service) : ListItem
    data class StaffItem(val staff: Staff) : ListItem
    data class StaffCarouselItem(val staffList: List<Staff>) : ListItem
}

data class Service(
    val id: Int,
    val name: String,
    val durationMinutes: Int,
    val price: Int
)

data class Staff(
    val id: Int,
    val name: String,
    val specialty: String,
    val experienceYears: Int
)
