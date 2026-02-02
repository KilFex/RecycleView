package com.elmodevs.recyclerviewexample

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.elmodevs.recyclerviewexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    val names = listOf<NameDataItem>(
        NameDataItem("jose", false),
        NameDataItem("juan", true),
        NameDataItem("mara", true),
        NameDataItem("jose", false),
        NameDataItem("jose", true),
    )


    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recycleView.layoutManager = LinearLayoutManager(this)
        binding.recycleView.adapter = NameAdapter(names)


    }
}