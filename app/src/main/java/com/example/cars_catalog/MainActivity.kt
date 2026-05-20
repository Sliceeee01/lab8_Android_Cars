package com.example.cars_catalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cars_catalog.data.Datasource
import com.example.cars_catalog.model.Car
import com.example.cars_catalog.ui.theme.Cars_CatalogTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Cars_CatalogTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CarsCatalogApp()
                }
            }
        }
    }
}

@Composable
fun CarCard(car: Car, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column {
            Image(
                painter = painterResource(car.imageResourceId),
                contentDescription = stringResource(car.titleResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = stringResource(car.titleResourceId),
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = stringResource(car.descriptionResourceId),
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun CarList(carList: List<Car>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(carList) { car ->
            CarCard(
                car = car,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun CarsCatalogApp() {
    CarList(
        carList = Datasource().loadCarList()
    )
}

@Preview(showBackground = true)
@Composable
fun CarCardPreview() {
    Cars_CatalogTheme {
        CarCard(
            car = Car(
                titleResourceId = R.string.car1,
                descriptionResourceId = R.string.car1_description,
                imageResourceId = R.drawable.cars1
            )
        )
    }
}