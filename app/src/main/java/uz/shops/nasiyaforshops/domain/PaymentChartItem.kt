package uz.shops.nasiyaforshops.domain

sealed class PaymentChartItem {

    data class DateHeader(val date: String) : PaymentChartItem()
    data class Payment(
        val title: String,
        val amount: String,
        val phone: String
    ) : PaymentChartItem()
}