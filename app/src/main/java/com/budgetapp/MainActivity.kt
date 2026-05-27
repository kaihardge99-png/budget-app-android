// Main Android Activity with Compose

package com.budgetapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.budgetapp.ui.theme.BudgetAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Handle CDR OAuth callback
        val intent = intent
        if (intent?.data?.scheme == "budgetapp") {
            val code = intent.data?.getQueryParameter("code")
            val state = intent.data?.getQueryParameter("state")
            // Handle OAuth callback - will implement in auth screen
        }

        setContent {
            BudgetAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainApp()
                }
            }
        }
    }
}

@Composable
fun MainApp() {
    // Navigation will be implemented here
    // For now, just a placeholder
    Text("Budget App - Coming Soon")
}

@Preview(showBackground = true)
@Composable
fun MainAppPreview() {
    BudgetAppTheme {
        MainApp()
    }
}
