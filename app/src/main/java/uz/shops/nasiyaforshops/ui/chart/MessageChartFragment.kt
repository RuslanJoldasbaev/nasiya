package uz.shops.nasiyaforshops.ui.chart

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.data.MessageChartData
import uz.shops.nasiyaforshops.databinding.FragmentMessageChartBinding
import uz.shops.nasiyaforshops.ui.adapters.MessageChartAdapter

class MessageChartFragment : Fragment(R.layout.fragment_message_chart) {

    private lateinit var binding: FragmentMessageChartBinding
    private lateinit var adapter: MessageChartAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentMessageChartBinding.bind(view)

        adapter = MessageChartAdapter(getMockMessages())
        binding.recyclerView.adapter = adapter

    }

    private fun getMockMessages(): List<MessageChartData> {
        return listOf(
            MessageChartData(
                "Aliyev Sanjar",
                "Salom, to‘lovni ertaga amalga oshiraman",
                "2025-09-15 12:45"
            ),
            MessageChartData(
                "Dilshod Abdullaev",
                "Rahmat, to‘lovingiz qabul qilindi",
                "2025-09-15 11:20"
            ),
            MessageChartData("Sanobar", "Yangi hisob raqamini yuboring", "2025-09-14 18:05"),
            MessageChartData(
                "Alisher Tojiyev",
                "To‘lov kechikib qolishi mumkin",
                "2025-09-14 10:30"
            )
        )
    }
}