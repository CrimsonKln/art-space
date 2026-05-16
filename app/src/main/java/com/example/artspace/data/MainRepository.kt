package com.example.artspace.data

import com.example.artspace.R

class MainRepository {
    data class PieceOfArt(
        val imageID: Int,
        val title: String,
        val authorAndYear: String
    )

    val pieceOfArtList = listOf(
        PieceOfArt(R.drawable.artlayout, "Piece of Compose", "CrimsonKln (2026)"),
        PieceOfArt(R.drawable.origin, "Origin", "CrimsonKln (2026)"),
        PieceOfArt(R.drawable.inception, "Inception", "CrimsonKln (2026)")
    )

    private var currentIndex = 0

    fun getCurrentArtwork() = pieceOfArtList[currentIndex]

    fun moveToNext() {
        if (currentIndex < pieceOfArtList.size - 1) {
            currentIndex++
        }
    }

    fun moveToPrevious() {
        if (currentIndex > 0) {
            currentIndex--
        }
    }

    fun canMoveNext() = currentIndex < pieceOfArtList.size - 1

    fun canMovePrevious() = currentIndex > 0
}