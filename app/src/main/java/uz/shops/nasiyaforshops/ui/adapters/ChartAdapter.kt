package uz.shops.nasiyaforshops.ui.adapters

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import uz.shops.nasiyaforshops.ui.chart.MessageChartFragment
import uz.shops.nasiyaforshops.ui.chart.PaymentsChartFragment

class ChartAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> MessageChartFragment()
            else -> PaymentsChartFragment()
        }
    }
}