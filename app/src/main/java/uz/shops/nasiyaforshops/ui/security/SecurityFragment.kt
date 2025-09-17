package uz.shops.nasiyaforshops.ui.security

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.databinding.FragmentSecurityBinding

class SecurityFragment : Fragment(R.layout.fragment_security) {

    private lateinit var binding: FragmentSecurityBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentSecurityBinding.bind(view)

        binding.btnNext.setOnClickListener {
            findNavController().navigate(
                SecurityFragmentDirections.actionSecurityFragmentToMainFragment()
            )
        }

        binding.icBack.setOnClickListener {
            findNavController().popBackStack()
        }

    }
}