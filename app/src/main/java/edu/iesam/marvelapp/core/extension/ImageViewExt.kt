package edu.iesam.marvelapp.core.extension

import android.widget.ImageView
import coil.ImageLoader
import coil.load

fun ImageView.loadUrl(url: String) {
    this.load(url)
}