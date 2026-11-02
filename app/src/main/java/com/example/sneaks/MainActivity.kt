package com.example.sneaks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.sneaks.data.Shoe
import com.example.sneaks.data.shoes
import com.example.sneaks.ui.theme.SneaksTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SneaksTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ProductUI(modifier = Modifier.padding())
                }
            }
        }
    }
}

@Composable
fun ProductUI(modifier: Modifier = Modifier){
    Scaffold(modifier = modifier,
        topBar = {
            TopAppBar()
        }
    ) {
        LazyVerticalStaggeredGrid(
            contentPadding = it,
            columns = StaggeredGridCells.Fixed(2)
            ) {
            items(shoes){ shoe ->
                Shoe(shoe)
            }
        }
    }
}

@Composable
fun Shoe(shoe: Shoe, modifier: Modifier = Modifier){
    Card(modifier = modifier) {
        Column() {
            ShoeImage(shoe.shoesImageResourceId)
            ShoeName(shoe.shoesNameResourceId)
        }
    }
}


@Composable
fun ShoeImage(@DrawableRes shoeImage: Int, modifier : Modifier = Modifier){
    Image(
        painter = painterResource(shoeImage),
        contentDescription = null
    )
}

@Composable
fun ShoeName(@StringRes shoeName: Int, modifier: Modifier = Modifier){
    Text(
        text = stringResource(shoeName),
        style = MaterialTheme.typography.displaySmall,
        modifier  = modifier.padding(dimensionResource(R.dimen.padding_small))
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(modifier: Modifier = Modifier){
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.displayLarge
            )
        }
    )
}

