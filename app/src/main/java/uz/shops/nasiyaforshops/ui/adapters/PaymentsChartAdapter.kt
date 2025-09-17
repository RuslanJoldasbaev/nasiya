package uz.shops.nasiyaforshops.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import uz.shops.nasiyaforshops.R
import uz.shops.nasiyaforshops.domain.PaymentChartItem

class PaymentsChartAdapter(private val items: List<PaymentChartItem>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val TYPE_DATE = 0
    private val TYPE_PAYMENT = 1

    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is PaymentChartItem.DateHeader -> TYPE_DATE
            is PaymentChartItem.Payment -> TYPE_PAYMENT
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_DATE) {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_data_header, parent, false)
            DateViewHolder(view)
        } else {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_payments_chart, parent, false)
            PaymentViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is PaymentChartItem.DateHeader -> (holder as DateViewHolder).bind(item)
            is PaymentChartItem.Payment -> (holder as PaymentViewHolder).bind(item)
        }
    }

    override fun getItemCount(): Int = items.size

    class DateViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvDate: TextView = itemView.findViewById(R.id.dateHeader)
        fun bind(item: PaymentChartItem.DateHeader) {
            tvDate.text = item.date
        }
    }

    class PaymentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.paymentTitle)
        private val tvAmount: TextView = itemView.findViewById(R.id.paymentAmount)
        private val tvPhone: TextView = itemView.findViewById(R.id.paymentPhone)

        fun bind(item: PaymentChartItem.Payment) {
            tvTitle.text = item.title
            tvAmount.text = item.amount
            tvPhone.text = item.phone
        }
    }
}