package uz.shops.nasiyaforshops.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.data.ClientData

class ClientsAdapter(private val list: List<ClientData>) :
    RecyclerView.Adapter<ClientsAdapter.ClientsViewHolder>() {


    class ClientsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tv_name)
        val tvPhone: TextView = itemView.findViewById(R.id.tv_phone)
        val tvAmount: TextView = itemView.findViewById(R.id.tv_amount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClientsViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_client, parent, false)
        return ClientsViewHolder(view)
    }

    override fun onBindViewHolder(holder: ClientsViewHolder, position: Int) {
        val client = list[position]
        holder.tvName.text = client.name
        holder.tvPhone.text = client.phone
        holder.tvAmount.text = client.amount
    }

    override fun getItemCount(): Int = list.size

}