package com.yorkkaty.eventos

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import coil.load

class ImagenCompletaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fullscreen_image)
        val img: ImageView = findViewById(R.id.fullImage)
        val uri = intent.getStringExtra(EXTRA_URI)
        img.setOnClickListener { finish() }
        img.load(uri)
    }

    companion object {
        private const val EXTRA_URI = "extra_uri"
        fun abrir(ctx: Context, uri: String) {
            val i = Intent(ctx, ImagenCompletaActivity::class.java)
            i.putExtra(EXTRA_URI, uri)
            ctx.startActivity(i)
        }
    }
}






