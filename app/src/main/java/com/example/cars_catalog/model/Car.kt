package com.example.cars_catalog.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Car(
    @StringRes val titleResourceId: Int,
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int
)