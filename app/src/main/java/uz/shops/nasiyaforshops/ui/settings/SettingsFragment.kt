package uz.shops.nasiyaforshops.ui.settings

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment(R.layout.fragment_settings) {

    private lateinit var binding: FragmentSettingsBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentSettingsBinding.bind(view)

    }
}