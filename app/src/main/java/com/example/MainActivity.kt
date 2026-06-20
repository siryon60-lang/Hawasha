package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.FirebaseManager
import com.example.ui.HawashaMainLayout
import com.example.ui.HawashaViewModel
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    
    // Programmatic Firebase initialization
    FirebaseManager.initialize(this)

    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        val viewModel: HawashaViewModel = viewModel()
        Surface {
          HawashaMainLayout(viewModel = viewModel)
        }
      }
    }
  }
}

