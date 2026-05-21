package com.github.FernandoNakasone.copadomundo.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.github.FernandoNakasone.copadomundo.ui.compenents.CopaDoMundoTopBar
import com.github.FernandoNakasone.copadomundo.ui.theme.CopaDoMundoTheme

@Composable
fun CopaDoMundoScreen(modifier: Modifier = Modifier){

    Scaffold(
        topBar = {
            CopaDoMundoTopBar(

            )
        }
    ) {
        innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            LazyRow() {  }

            Column() {  }
        }


    }

}