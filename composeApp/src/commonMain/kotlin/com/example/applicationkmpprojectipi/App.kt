package com.example.applicationkmpprojectipi

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.applicationkmpprojectipi.presentation.ui.screens.SearchScreen
import com.example.applicationkmpprojectipi.presentation.viewmodel.MainViewModel

@Composable
@Preview
fun App() {
    MaterialTheme {

        //Exo 2
        SearchScreen()

        //Exo 1
//        var showContent by remember { mutableStateOf(false) }
//        Column(
//            modifier = Modifier
//                .background(MaterialTheme.colorScheme.primaryContainer)
//                .safeContentPadding()
//                .fillMaxSize(),
//            horizontalAlignment = Alignment.CenterHorizontally,
//        ) {
//            Button(onClick = { showContent = !showContent }) {
//                Text("Click me!")
//            }
//            AnimatedVisibility(showContent) {
//                val greeting = remember { Greeting().greet() }
//                Column(
//                    modifier = Modifier.fillMaxWidth(),
//                    horizontalAlignment = Alignment.CenterHorizontally,
//                ) {
//                    Text("compose: $greeting")
//                    Text(stringResource(Res.string.my_label))
//
//                    Image(painterResource(Res.drawable.compose_multiplatform),
//                        "Image de base")
//
//                    Image(painter=painterResource(Res.drawable.error),
//                        contentDescription = "Image d'erreur")
//                }
//            }
//        }
    }
}