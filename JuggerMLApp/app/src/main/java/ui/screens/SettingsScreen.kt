package ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.juggerml.R
import com.example.juggerml.ui.theme.JuggerMLTheme

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun SettingsScreen(onSettingsOut: () -> Unit = {}) {
    JuggerMLTheme {
        Scaffold(topBar =  {
            TopAppBar(
                title = {Text(stringResource(R.string.titulo_SettingsScreen))}
            )
        }, bottomBar = { NavigationBar() {
            Button(onClick = onSettingsOut) {
                Text("Salir ajustes")
            }
        } }) { innerPadding ->
            Box(
                Modifier.padding(innerPadding).
                fillMaxSize())
            {


            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    "Ajustes generales",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 15.dp)
                )
                var idioma by rememberSaveable { mutableStateOf("") }
                TextField(
                    modifier = Modifier.padding(top = 20.dp),
                    value = idioma,
                    singleLine = true,
                    label = { Text("Idioma") },
                    onValueChange = { nuevoValor ->
                        idioma = nuevoValor
                    })
            }
            }
        }
    }
}







