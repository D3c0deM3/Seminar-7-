package uz.ttpu.composearchlab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import uz.ttpu.composearchlab.ui.signin.SignInRoute
import uz.ttpu.composearchlab.ui.taste.TastePickerRoute
import uz.ttpu.composearchlab.ui.theme.ComposeArchLabTheme

/** The screen each task asks for in setContent. Change it to run an earlier task again. */
enum class LabScreen { Name, News, SignIn, TastePicker }

private val CURRENT_SCREEN = LabScreen.TastePicker

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeArchLabTheme {
                when (CURRENT_SCREEN) {
                    LabScreen.Name -> Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                        NameScreen(Modifier.padding(innerPadding))           // Tasks 2-3
                    }
                    LabScreen.News -> Scaffold(Modifier.fillMaxSize()) { innerPadding ->
                        NewsScreen(Modifier.padding(innerPadding))           // Task 4
                    }
                    LabScreen.SignIn -> SignInRoute()                        // Tasks 7-9 (own Scaffold)
                    LabScreen.TastePicker -> TastePickerRoute()              // Tasks 13-14 (own Scaffold)
                }
            }
        }
    }
}

@Composable
fun NameField(
    name: String,
    onNameChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = name,
        onValueChange = onNameChange,
        label = { Text("Name") },
        modifier = modifier
    )
}

@Composable
fun NameScreen(modifier: Modifier = Modifier) {
    // rememberSaveable stores the value in a Bundle, which survives the activity being recreated on rotation; plain remember is lost with it.
    var name by rememberSaveable { mutableStateOf("") }

    Column(modifier.padding(24.dp)) {
        NameField(name = name, onNameChange = { name = it })
        Text("Hello, $name!")
    }
}

@Preview(showBackground = true)
@Composable
fun NameFieldPreview() {
    ComposeArchLabTheme {
        NameField(name = "Amin", onNameChange = {})
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeArchLabTheme {
        Greeting("Android")
    }
}


