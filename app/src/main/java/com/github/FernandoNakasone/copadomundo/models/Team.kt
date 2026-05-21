package com.github.FernandoNakasone.copadomundo.models

import androidx.annotation.DrawableRes
import com.github.FernandoNakasone.copadomundo.R

class Team (
    val nome: String,
    val grupo: Group,
    val pontos: Int,
    @DrawableRes var brasao: Int = R.drawable.ic_launcher_background
)