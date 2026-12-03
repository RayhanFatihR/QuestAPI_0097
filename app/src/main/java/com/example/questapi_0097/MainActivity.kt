package com.example.questapi_0097

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.questapi_0097.uicontroller.DataSiswaApp
import com.example.questapi_0097.ui.theme.QuestAPI_0097Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuestAPI_0097Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    DataSiswaApp()
                }
            }
        }
    }
}