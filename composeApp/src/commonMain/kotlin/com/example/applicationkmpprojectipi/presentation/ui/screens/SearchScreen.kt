package com.example.applicationkmpprojectipi.presentation.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.applicationkmpprojectipi.presentation.viewmodel.MainViewModel

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SearchScreenPreview() {
    //Il faut remplacer NomVotreAppliTheme par le thème de votre application
    //Utilisé par exemple dans MainActivity.kt sous setContent {...}
    MaterialTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            SearchScreen(modifier = Modifier.padding(innerPadding))
        }
    }
}

@Composable
fun SearchScreen(modifier: Modifier = Modifier, mainViewModel : MainViewModel = MainViewModel()) {
//    Row(modifier= modifier) {
//        println("SearchScreen()")
//        Text(text = "Text1",fontSize = 20.sp)
//        Spacer(Modifier.size(8.dp))
//        Text(text = "Text2",fontSize = 14.sp)
//    }

//    Column(modifier= modifier) {
//        println("SearchScreen()")
//        Text(text = "Text3",fontSize = 20.sp)
//        Spacer(Modifier.size(8.dp))
//        Text(text = "Text4",fontSize = 14.sp)
//    }

//    Column(modifier= modifier.fillMaxSize()) {
//        Text(text = "Text1",fontSize = 20.sp)
//        Spacer(Modifier.size(8.dp))
//        Text(text = "Text2",fontSize = 14.sp)
//        PictureRowItem("PictureRowItem1", Color.Blue)
//        PictureRowItem("PictureRowItem2", Color.Yellow)
//        PictureRowItem("PictureRowItem3", Color.Green)
//    }

    val list = mainViewModel.dataList.collectAsStateWithLifecycle().value

    Column(modifier = modifier.fillMaxSize()) {

        list.forEach { photographer ->
            PictureRowItem(
                stageName = photographer.stageName,
                story = photographer.story,
                photoUrl = photographer.photoUrl,
                color = Color.Blue
            )
            Spacer(Modifier.size(12.dp))
        }
    }
}

@Composable
fun PictureRowItem(stageName: String, story: String, photoUrl: String, color: Color) {
    Column {
        Text(
            text = stageName,
            color = color,
            fontSize = 18.sp
        )
        Text(text = story)
        Text(text = photoUrl, fontSize = 12.sp)
    }
}
