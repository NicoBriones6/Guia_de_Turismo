package com.nbo.listadodelugares.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.nbo.listadodelugares.R
import com.nbo.listadodelugares.databinding.ActivityTurismDetailBinding
import com.nbo.listadodelugares.model.Turism

class TurismDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTurismDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityTurismDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bundle = intent.extras?.getBundle("BUNDLE")
        val store = bundle?.getParcelable<Turism>("TURISM")

        if (store != null) {
            Log.i("INFORMATION", store.name)
        }

        binding.run {
            store?.run {
                textViewTurismName.text = name
                textViewTurismAddress.text = ubication

                textViewTurismAddress.setOnClickListener {
                    val geoIntentUri = Uri.parse("geo:0,0?q=$ubication")
                    val mapIntent = Intent(Intent.ACTION_VIEW, geoIntentUri)
                    mapIntent.setPackage("com.google.android.apps.maps")
                    startActivity(mapIntent)
                }

                textViewTurismName.setOnClickListener {
                    val intent = Intent.makeMainSelectorActivity(
                        Intent.ACTION_MAIN,
                        Intent.CATEGORY_APP_EMAIL
                    )
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    startActivity(Intent.createChooser(intent, "Email"))
                }

                textViewTurismCoord.text = coord
                textViewTurismHistory.text = description

                Glide.with(applicationContext)
                    .load(photo)
                    .centerCrop()
                    .error(R.drawable.baseline_error_outline_24)
                    .into(imageViewTurism)
            }
        }
    }
}