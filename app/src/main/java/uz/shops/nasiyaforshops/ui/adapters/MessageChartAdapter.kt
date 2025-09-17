package uz.shops.nasiyaforshops.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.data.MessageChartData

class MessageChartAdapter(private val list: List<MessageChartData>) :
    RecyclerView.Adapter<MessageChartAdapter.MessageChartViewHolder>() {

    class MessageChartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvSender: TextView = itemView.findViewById(R.id.tvSender)
        val tvMessage: TextView = itemView.findViewById(R.id.tvMessage)
        val tvDate: TextView = itemView.findViewById(R.id.tvDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageChartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_message_chart, parent, false)
        return MessageChartViewHolder(view)
    }

    override fun onBindViewHolder(holder: MessageChartViewHolder, position: Int) {
        val message = list[position]
        holder.tvSender.text = message.sender
        holder.tvMessage.text = message.message
        holder.tvDate.text = message.date
    }

    override fun getItemCount(): Int = list.size
}