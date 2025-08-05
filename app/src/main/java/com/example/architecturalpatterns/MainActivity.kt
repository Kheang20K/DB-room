package com.example.architecturalpatterns

import android.app.Application
import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.architecturalpatterns.ui.theme.ArchitecturalPatternsTheme
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.edit
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArchitecturalPatternsTheme {
//                SharedPreferences()
//                DataStores()
                DataBaseScreen()
            }
        }
    }
}

@Composable
fun SharedPreferences() {
    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("MyPref", Context.MODE_PRIVATE)

    var input by remember { mutableStateOf("") }
    var saveText by remember { mutableStateOf("") }

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        OutlinedTextField(
            value = input,
            onValueChange = {input = it},
            label = { Text("Enter text") },
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                sharedPref.edit() { putString("username", input) }
                saveText = "Text saved"
            },
            modifier = Modifier.padding(16.dp)

        ) {
            Text("Save")
        }

        Button(
            onClick = {
                val name = sharedPref.getString("username", "No Name Found")
                saveText = name ?: ""
            },
            modifier = Modifier.padding(16.dp
            )
        ) {
            Text("Load")
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "Saved value: $saveText")
    }
}


val Context.dataStore by preferencesDataStore("MyDataStore")
@Composable
fun DataStores(){
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    var input by remember { mutableStateOf("") }
    var savedName by remember { mutableStateOf("") }

    val NAME_KEY = stringPreferencesKey("username")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ){
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Enter name") },
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Button(
            onClick = {
                scope.launch {
                    context.dataStore.edit { settings ->
                        settings[NAME_KEY] = input
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text(text = "Save") }
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                scope.launch {
                    val prefs: Preferences = context.dataStore.data.first()
                    savedName = prefs[NAME_KEY]?: "No name"
                }
            },
            modifier = Modifier.fillMaxWidth()

        ) {
            Text(text = "Load")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text("Saved name: $savedName")
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ArchitecturalPatternsTheme {
//        SharedPreferences()
//        DataStores()


    }
}