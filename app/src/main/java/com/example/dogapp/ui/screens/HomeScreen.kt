package com.example.dogapp.ui.screens

import android.app.PictureInPictureUiState
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.dogapp.R
import com.example.dogapp.model.DogPhoto
import com.example.dogapp.viewmodel.DogUiState


@Composable

fun HomeScreen(
    dogUiState:DogUiState,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
                ){
    when(dogUiState){
        is DogUiState.Loading -> LoadingScreen(modifier = modifier.fillMaxSize())
        is DogUiState.Success -> PhotosGridScreen(dogUiState.photos)//,modifier = modifier.fillMaxSize())
        is DogUiState.Error -> ErrorScreen(modifier = modifier.fillMaxSize())
    }

}

@Composable
fun DogPhotoCard(photo: DogPhoto, modifier: Modifier){
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ){AsyncImage(
        model = ImageRequest.Builder(context = LocalContext.current)
            .data(photo.url)
            .crossfade(true) //
            .build(),
        contentDescription = stringResource(R.string.dog_image),
        modifier = modifier,
        error = painterResource(R.drawable.error_404),
        placeholder = painterResource(R.drawable.carga),
        contentScale = ContentScale.Fit

    )
    }

}

/*
@Composable
fun DogPhotoCard(photo: DogPhoto, modifier: Modifier){
    Card(
        modifier = modifier, // Aquí debes usar el modificador que se pasa
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ){
        AsyncImage(
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(photo.url)
                .crossfade(true)
                .build(),
            contentDescription = stringResource(R.string.dog_image),
            modifier = Modifier.fillMaxSize(), // Usa un nuevo modificador para el AsyncImage
            error = painterResource(R.drawable.error_404),
            placeholder = painterResource(R.drawable.carga),
            contentScale = ContentScale.Crop // Usa ContentScale.Crop para que las imágenes se ajusten a la tarjeta
        )
    }
}

*/

/*
@Composable
fun DogPhotoCard(photo: DogPhoto, modifier: Modifier){
    // La imagen debe estar dentro de la Card para que el layout funcione correctamente
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        AsyncImage(
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(photo.url)
                .crossfade(true)
                .build(),
            contentDescription = stringResource(R.string.dog_image),
            modifier = Modifier.fillMaxSize(), // La imagen debe rellenar el espacio de la Card
            error = painterResource(R.drawable.error_404),
            placeholder = painterResource(R.drawable.carga),
            contentScale = ContentScale.Crop // Usa Crop para que la imagen no se distorsione
        )
    }
}*/



@Composable
fun ErrorScreen(modifier: Modifier = Modifier){
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(painter = painterResource(id = R.drawable.error_load)
            , contentDescription = "Error Loading" )
        Text(text = stringResource(R.string.problem_with_connection))
    }
}

@Composable
fun PhotosGridScreen(
    photos: List<DogPhoto>,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(1.dp)
) {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(200.dp),
        modifier = modifier,
        //modifier = Modifier.padding(horizontal = 4.dp),
        //contentPadding = contentPadding
        contentPadding = PaddingValues(1.dp)
    ) {
        items(
            items = photos

        ){
            photo -> DogPhotoCard(photo = photo,
                modifier = Modifier
                    .padding(4.dp)
                    .fillMaxWidth()
                    .aspectRatio(1.5f)
            )
        }
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(modifier = modifier,
        contentAlignment = Alignment.Center
    ){
        Image(painter = painterResource(id = R.drawable.loader),
            contentDescription = "Loading")
    }
}

@Composable
fun ResultScreen(photos:String, modifier: Modifier = Modifier){
    Box(modifier = modifier,
        contentAlignment = Alignment.Center
    ){
        Text(text = photos )
    }
}