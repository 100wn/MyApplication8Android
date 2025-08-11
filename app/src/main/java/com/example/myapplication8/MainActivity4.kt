package com.example.myapplication8

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import kotlin.random.Random
import android.widget.TextView
import android.widget.Toast

class MainActivity4 : AppCompatActivity() {
    var animal  = 0
    val array = Array()
    val random = Random
    private var backPressedTime: Long = 0
    private var backToast: Toast? = null

    override fun onBackPressed() {
        val intent = Intent(this, MainActivity3::class.java)
        startActivity(intent)
        finish()
        super.onBackPressed()
        return
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main4)
        randAnimal()
        val start:Button = findViewById(R.id.btn_start)
        start.setOnClickListener {
            randAnimal()
        }
        val button:Button = findViewById(R.id.button_next3)
        button.setOnClickListener {
            val intent = Intent(this, MainActivity5::class.java)
            startActivity(intent)
            finish()
        }

    }
    fun randAnimal(){
        val name = findViewById<View>(R.id.name) as TextView
        val picture = findViewById<View>(R.id.picture) as ImageView
        val voic = findViewById<View>(R.id.voic) as TextView
        animal = random.nextInt(5)
        name.setText(array.arr1.get(animal))
        picture.setImageResource(array.arr2.get(animal))
        voic.setText(array.arr3.get(animal))
    }
}