package com.example.objectmovie.presentation.reservation.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.objectmovie.reservation.domain.reservation.Reservation
import com.example.objectmovie.databinding.ItemReservationBinding

class ReservationListAdapter(
) : ListAdapter<Reservation, ReservationListAdapter.ViewHolder>(ReservationDiffUtil) {

    class ViewHolder(private val binding: ItemReservationBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(reservation: Reservation) {
            binding.textCustomer.text = reservation.customer.type.name
            binding.textSeat.text = reservation.seatClass?.name
            binding.textSnack.text = reservation.snacks.orEmpty().joinToString(" + ")
            binding.textPrice.text = reservation.fee.toString()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemReservationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

object ReservationDiffUtil : DiffUtil.ItemCallback<Reservation>(){
    override fun areItemsTheSame(
        oldItem: Reservation,
        newItem: Reservation
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: Reservation,
        newItem: Reservation
    ): Boolean {
        return oldItem == newItem
    }

}