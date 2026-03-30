package com.example.labonclass

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val lvUsers = findViewById<ListView>(R.id.lvUsers)
        val userArrayList = ArrayList<User>()

        userArrayList.add(User("Khánh", "Viet Nam"))
        userArrayList.add(User("Marla", "San Francisco"))
        userArrayList.add(User("Sarah", "San Marco"))

        val adapter = UserAdapter(this, userArrayList)
        lvUsers.adapter = adapter
    }
}