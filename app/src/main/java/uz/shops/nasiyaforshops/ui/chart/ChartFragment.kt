package uz.shops.nasiyaforshops.ui.chart

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayoutMediator
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.databinding.FragmentChartBinding
import uz.shops.nasiyaforshops.ui.adapters.ChartAdapter

class ChartFragment : Fragment(R.layout.fragment_chart) {

    private lateinit var binding: FragmentChartBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentChartBinding.bind(view)

        val adapter = ChartAdapter(this)
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            when (position) {
                0 -> tab.text = "Xabarlar tarixi"
                1 -> tab.text = "To'lovlar tarixi"
            }
        }.attach()
    }
}