package com.example.myapplication8

import android.content.Intent
import android.graphics.Typeface
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity3 : AppCompatActivity() {
    var title: TextView? = null

    override fun onBackPressed() {
        val intent = Intent(this, MainActivity2::class.java)
        startActivity(intent)
        finish()
        super.onBackPressed()
        return

    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main3)
        title = findViewById(R.id.text_TextView);
        val button:Button = findViewById(R.id.button_next2)
        setFonts();
        button.setOnClickListener {
            val intent = Intent(this, MainActivity4::class.java)
            startActivity(intent)
            finish()
        }
    }
    fun setFonts(){
        val type = Typeface.createFromAsset(assets,"SAGRADA.otf")
        title!!.typeface = type
    }
}