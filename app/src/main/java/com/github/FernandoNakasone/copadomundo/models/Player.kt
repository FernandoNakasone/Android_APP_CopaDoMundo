package com.github.FernandoNakasone.copadomundo.models

import androidx.annotation.DrawableRes
import com.github.FernandoNakasone.copadomundo.R

class Player (
    val nome: String,
    val posicao: PlayerPosition,
    @DrawableRes var imageRes: Int = R.drawable.ic_launcher_background,
    val numCamisa: Int,
    val partidas: Int,
    val gols: Int,
    val assistencia: Int,
)
