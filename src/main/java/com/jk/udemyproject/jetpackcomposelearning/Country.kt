package com.jk.udemyproject.jetpackcomposelearning

import android.annotation.SuppressLint
import kotlinx.serialization.Serializable


@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class Country(
    val name: String,
    val code: String
)
