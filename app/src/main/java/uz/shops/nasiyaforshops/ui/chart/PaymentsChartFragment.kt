package uz.shops.nasiyaforshops.ui.chart

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.databinding.FragmentPaymentsChartBinding
import uz.shops.nasiyaforshops.domain.PaymentChartItem
import uz.shops.nasiyaforshops.ui.adapters.PaymentsChartAdapter

class PaymentsChartFragment : Fragment(R.layout.fragment_payments_chart) {

    private lateinit var binding: FragmentPaymentsChartBinding
    private lateinit var adapter: PaymentsChartAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentPaymentsChartBinding.bind(view)

        adapter = PaymentsChartAdapter(getMockPayments())
        binding.recyclerView.adapter = adapter


    }


    private fun getMockPayments(): List<PaymentChartItem> {
        return listOf(
            PaymentChartItem.DateHeader("2025-09-15"),
            PaymentChartItem.Payment("To‘lov #1", "-1,200,000 so‘m", "+998 91 123 45 67"),
            PaymentChartItem.Payment("To‘lov #2", "-500,000 so‘m", "+998 90 654 32 10"),
            PaymentChartItem.DateHeader("2025-09-14"),
            PaymentChartItem.Payment("To‘lov #3", "-300,000 so‘m", "+998 93 111 22 33"),
            PaymentChartItem.Payment("To‘lov #4", "-750,000 so‘m", "+998 94 555 66 77"),
        )
    }
}