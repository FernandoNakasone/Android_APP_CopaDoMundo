package com.github.FernandoNakasone.copadomundo.ui.compenents

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.painterResource
import com.github.FernandoNakasone.copadomundo.R


@Composable
fun AppLogo(){
    Row{
        Image(painter = painterResource(R.drawable.icon_trophy), contentDescription = "trofeu")
        Text("Copa Do Mundo",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}