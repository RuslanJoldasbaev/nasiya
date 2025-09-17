package uz.shops.nasiyaforshops.ui.clients

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.data.ClientData
import uz.shops.nasiyaforshops.databinding.FragmentClientsBinding
import uz.shops.nasiyaforshops.ui.adapters.ClientsAdapter

class ClientsFragment : Fragment(R.layout.fragment_clients) {

    private lateinit var binding: FragmentClientsBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding = FragmentClientsBinding.bind(view)


        binding.recyclerView.adapter = ClientsAdapter(getDummyClients())

    }

    private fun getDummyClients(): List<ClientData> {
        return listOf(
            ClientData("Rahmatulloh Madraximov", "+998 91 123 45 67", "-800 000 so‘m"),
            ClientData("Lutfulloh To‘rayev", "+998 91 123 45 67", "-56 861 000 so‘m"),
            ClientData("Avazbek Solijonov", "+998 91 123 45 67", "-14 786 000 so‘m"),
            ClientData("Madina Mavlonova", "+998 91 123 45 67", "300 000 so‘m")
        )
    }
}