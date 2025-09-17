package uz.shops.nasiyaforshops.ui.splash

import android.os.Bundle
import android.os.Handler
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import org.koin.android.ext.android.inject
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.databinding.FragmentSplashBinding
import uz.shops.nasiyaforshops.utils.LocalStorage

class SplashFragment : Fragment(R.layout.fragment_splash) {

    private lateinit var binding: FragmentSplashBinding
    private val localStorage: LocalStorage by inject()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentSplashBinding.bind(view)
        setupData()

    }

    private fun setupData() {
        val handler = Handler()
        handler.postDelayed({
            if (localStorage.isLogin) {
                findNavController().navigate(
                    SplashFragmentDirections.actionSplashFragmentToMainFragment()
                )
            } else {
                findNavController().navigate(
                    SplashFragmentDirections.actionSplashFragmentToLoginFragment()
                )
            }
        }, 600)
    }
}