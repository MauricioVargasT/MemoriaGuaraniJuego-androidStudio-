// --- CORRECCIÓN 1: El nombre del paquete ahora coincide con la ruta del archivo ---
package com.example.memoriaguarani

import android.animation.AnimatorInflater
import android.animation.AnimatorSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
// --- CORRECCIÓN 2: El import ahora usa el paquete correcto ---
import com.example.memoriaguarani.databinding.ItemCardBinding

class CardAdapter(
    private val cards: List<MemoryCard>,
    private val onCardClicked: (position: Int) -> Unit
) : RecyclerView.Adapter<CardAdapter.CardViewHolder>() {

    inner class CardViewHolder(private val binding: ItemCardBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(card: MemoryCard) {
            val front: TextView = binding.tvFront
            val back: TextView = binding.tvBack

            front.visibility = if (card.isFaceUp || card.isMatched) View.GONE else View.VISIBLE
            back.visibility = if (card.isFaceUp || card.isMatched) View.VISIBLE else View.GONE

            back.text = card.content

            binding.cardView.alpha = if (card.isMatched) 0.4f else 1.0f

            binding.cardView.setOnClickListener {
                if (!card.isFaceUp && !card.isMatched) {
                    onCardClicked(adapterPosition)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val binding = ItemCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        holder.bind(cards[position])
    }

    override fun getItemCount(): Int = cards.size
}

