// --- CORRECCIÓN 1: PAQUETE CORRECTO ---
package com.example.memoriaguarani

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
// --- CORRECCIÓN 2: IMPORT CORRECTO PARA VIEW BINDING ---
import com.example.memoriaguarani.databinding.ActivityMainBinding
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: CardAdapter
    // El tamaño del tablero ahora se calcula dinámicamente
    // private var boardSize = 4 (ya no es necesario)
    private val handler = Handler(Looper.getMainLooper())

    // Estado del juego
    private val cards = mutableListOf<MemoryCard>()
    private var indexOfSingleSelectedCard: Int? = null
    private var pairsFound = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // La inicialización con ViewBinding es correcta
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupGame()

        binding.btnRestart.setOnClickListener {
            setupGame()
        }
    }

    private fun setupGame() {
        val sample = sampleCards()
        cards.clear()
        cards.addAll(sample)
        cards.shuffle(Random(System.currentTimeMillis()))

        adapter = CardAdapter(cards) { position -> onCardClicked(position) }
        val spanCount = 3 // Número de columnas
        binding.rvBoard.layoutManager = GridLayoutManager(this, spanCount)
        binding.rvBoard.adapter = adapter

        pairsFound = 0
        indexOfSingleSelectedCard = null
        binding.tvStatus.text = "Empareja las tarjetas"
    }

    private fun onCardClicked(position: Int) {
        val card = cards[position]

        if (card.isFaceUp || card.isMatched) return

        if (indexOfSingleSelectedCard == null) {
            restoreCards()
            indexOfSingleSelectedCard = position
        } else {
            checkForMatch(indexOfSingleSelectedCard!!, position)
            indexOfSingleSelectedCard = null
        }

        // Voltea la tarjeta actual
        card.isFaceUp = !card.isFaceUp
        adapter.notifyItemChanged(position)
    }

    private fun restoreCards() {
        for (i in cards.indices) {
            if (!cards[i].isMatched) {
                cards[i].isFaceUp = false
            }
        }
        adapter.notifyDataSetChanged()
    }

    private fun checkForMatch(position1: Int, position2: Int) {
        val card1 = cards[position1]
        val card2 = cards[position2]

        if (card1.id == card2.id) { // --- CORRECCIÓN 3: Usar 'id' para comparar ---
            card1.isMatched = true
            card2.isMatched = true
            pairsFound++
            binding.tvStatus.text = "Pares encontrados: $pairsFound / ${cards.size / 2}"

            if (pairsFound == cards.size / 2) {
                handler.postDelayed({
                    Toast.makeText(this, "¡Felicidades! Completaste el juego.", Toast.LENGTH_LONG).show()
                }, 500)
            }
        } else {
            handler.postDelayed({
                card1.isFaceUp = false
                card2.isFaceUp = false
                adapter.notifyItemChanged(position1)
                adapter.notifyItemChanged(position2)
            }, 800)
        }
    }

    // --- CORRECCIÓN 4: Actualizar MemoryCard para que tenga un 'id' ---
    private fun sampleCards(): List<MemoryCard> {
        val pairs = mutableListOf<MemoryCard>()
        var id = 1

        fun addPair(guarani: String, esp: String) {
            pairs.add(MemoryCard(id, guarani))
            pairs.add(MemoryCard(id, esp))
            id++
        }

        addPair("Ñandutí", "Encaje")
        addPair("Karai", "Señor")
        addPair("Kuñakarai", "Señora")
        addPair("Tekoha", "Territorio")
        addPair("Ava", "Gente")
        addPair("Ñe'ẽ", "Idioma")
        // Si necesitas más columnas, añade más pares aquí

        return pairs
    }
}

