package com.example.iraapp.data

import com.example.iraapp.model.DataItem
import com.example.iraapp.model.Language

object SampleData {

    val tiles = listOf(
        DataItem(
            id = "1",
            name = "Hello",
            language = Language.English,
            pictureUri = "sample_image1",
            createdOn = System.currentTimeMillis(),
            category = "Greeting",
            favorite = true,
            audioFileUri = "android.resource://com.example.iraapp/raw/sample_audio"
        ),
        DataItem(
            id = "2",
            name = "Bike",
            language = Language.English,
            pictureUri = "sample_image2",
            createdOn = System.currentTimeMillis(),
            category = "Objects",
            audioFileUri = ""
        ),
        DataItem(
            id = "3",
            name = "Auto",
            language = Language.English,
            pictureUri = "sample_image3",
            createdOn = System.currentTimeMillis(),
            category = "Greeting",
            favorite = true,
            audioFileUri = "android.resource://com.example.iraapp/raw/sample_audio2"
        ),
    )
}
