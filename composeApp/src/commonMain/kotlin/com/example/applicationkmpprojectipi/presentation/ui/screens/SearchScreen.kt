package com.example.applicationkmpprojectipi.presentation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import applicationkmpprojectipi.composeapp.generated.resources.Res
import applicationkmpprojectipi.composeapp.generated.resources.error
import coil3.compose.AsyncImage
import com.example.applicationkmpprojectipi.data.remote.PhotographerDTO
import com.example.applicationkmpprojectipi.presentation.viewmodel.MainViewModel
import org.jetbrains.compose.resources.painterResource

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


    Column(modifier = modifier.fillMaxSize().background(Color.LightGray).padding(8.dp)) {
        val list = mainViewModel.dataList.collectAsStateWithLifecycle().value

        list.forEach { photographer ->
            PictureRowItem(data = photographer)
            Spacer(modifier = Modifier.size(12.dp))
        }

    }
}

@Composable
fun PictureRowItem(
    modifier: Modifier = Modifier,
    data: PhotographerDTO
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(8.dp)
    ) {
        AsyncImage(
            model = data.photoUrl,
            contentDescription = data.stageName,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .width(90.dp)
                .height(90.dp),
            error = painterResource(Res.drawable.error)
        )

        Spacer(modifier = Modifier.size(8.dp))

        Column {
            Text(
                text = data.stageName,
                color = Color.Black,
                fontSize = 20.sp
            )

            Text(
                text = data.story.take(20),
                color = Color.Blue,
                fontSize = 14.sp
            )
        }
    }
}
