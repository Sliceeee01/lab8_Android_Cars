package com.example.cars_catalog.data

import com.example.cars_catalog.R
import com.example.cars_catalog.model.Car

class Datasource {
    fun loadCarList(): List<Car> {
        return listOf(
            Car(
                titleResourceId = R.string.car1,
                descriptionResourceId = R.string.car1_description,
                imageResourceId = R.drawable.cars1
            ),
            Car(
                titleResourceId = R.string.car2,
                descriptionResourceId = R.string.car2_description,
                imageResourceId = R.drawable.cars2
            ),
            Car(
                titleResourceId = R.string.car3,
                descriptionResourceId = R.string.car3_description,
                imageResourceId = R.drawable.cars3
            ),
            Car(
                titleResourceId = R.string.car4,
                descriptionResourceId = R.string.car4_description,
                imageResourceId = R.drawable.cars4
            ),
            Car(
                titleResourceId = R.string.car5,
                descriptionResourceId = R.string.car5_description,
                imageResourceId = R.drawable.cars5
            ),
            Car(
                titleResourceId = R.string.car6,
                descriptionResourceId = R.string.car6_description,
                imageResourceId = R.drawable.cars6
            ),
            Car(
                titleResourceId = R.string.car7,
                descriptionResourceId = R.string.car7_description,
                imageResourceId = R.drawable.cars7
            ),
            Car(
                titleResourceId = R.string.car8,
                descriptionResourceId = R.string.car8_description,
                imageResourceId = R.drawable.cars8
            ),
            Car(
                titleResourceId = R.string.car9,
                descriptionResourceId = R.string.car9_description,
                imageResourceId = R.drawable.cars9
            ),
            Car(
                titleResourceId = R.string.car10,
                descriptionResourceId = R.string.car10_description,
                imageResourceId = R.drawable.cars10
            )
        )
    }
}