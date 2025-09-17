package uz.shops.nasiyaforshops.ui.main

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.databinding.FragmentMainBinding

class MainFragment : Fragment(R.layout.fragment_main) {

    private lateinit var binding: FragmentMainBinding
    private lateinit var navController: NavController

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentMainBinding.bind(view)
        setupData()

    }

    private fun setupData() {

        val navHostFragment =
            childFragmentManager.findFragmentById(R.id.fragment_container_main) as NavHostFragment

        navController = navHostFragment.navController

        binding.bottomNavi.setupWithNavController(navController)
    }
}