package com.example.memoriaguarani

/**
 * Representa el estado de una única tarjeta en el juego de memoria.
 *
 * @property id El identificador único para el par de tarjetas.
 * @property content El texto o identificador de la tarjeta (la palabra en guaraní).
 * @property isFaceUp Verdadero si la tarjeta está boca arriba, falso si está boca abajo.
 * @property isMatched Verdadero si la tarjeta ya ha sido emparejada correctamente.
 */
data class MemoryCard(
    val id: Int,
    val content: String,
    var isFaceUp: Boolean = false,
    var isMatched: Boolean = false
)