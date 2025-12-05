package com.example.lab2android

class FavoritesRepository {

    fun getMixedList(): List<ListItem> = buildList {
        val services = listOf(
            Service(1, "Стрижка", 45, 300),
            Service(2, "Манікюр", 60, 400),
            Service(3, "Педикюр", 60, 450),
            Service(4, "Фарбування волосся", 90, 1200),
            Service(5, "Масаж обличчя", 30, 250)
        )

        val staff = listOf(
            Staff(1, "Олена", "Перукар", 5),
            Staff(2, "Марія", "Майстер манікюру", 3),
            Staff(3, "Ірина", "Косметолог", 7),
            Staff(4, "Софія", "Майстер педикюру", 4),
            Staff(5, "Анастасія", "Масажист", 6)
        )

        val carouselStaff = listOf(
            Staff(101, "Вікторія", "Перукар-стиліст", 10),
            Staff(102, "Катерина", "Косметолог", 8),
            Staff(103, "Наталія", "Майстер манікюру", 6),
            Staff(104, "Людмила", "Масажист", 9)
        )

        add(ListItem.HeaderItem("Послуги - Частина 1"))
        services.take(2).forEach { add(ListItem.ServiceItem(it)) }

        add(ListItem.HeaderItem("Рекомендовані майстри"))
        add(ListItem.StaffCarouselItem(carouselStaff))

        add(ListItem.HeaderItem("Всі майстри"))
        staff.forEach { add(ListItem.StaffItem(it)) }

        add(ListItem.HeaderItem("Послуги - Частина 2"))
        services.drop(2).forEach { add(ListItem.ServiceItem(it)) }
    }
}
