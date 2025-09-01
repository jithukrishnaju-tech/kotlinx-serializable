package com.jk.udemyproject.jetpackcomposelearning

import android.content.Context
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.serialization.json.Json

class CountriesViewModel : ViewModel() {
    private val _countries = MutableStateFlow<List<Country>>(emptyList())
    val countries = _countries.asStateFlow()

    private val json = Json { ignoreUnknownKeys = true }

    fun loadCountries(context: Context) {
        val jsonString = getJsonStringFromRaw(context)
        val countryList = json.decodeFromString<List<Country>>(jsonString)
        _countries.value = countryList
    }

    fun getJsonStringFromRaw(context: Context): String{
        return context.resources.openRawResource(R.raw.counties).bufferedReader().use { it.readText() }
    }
}
