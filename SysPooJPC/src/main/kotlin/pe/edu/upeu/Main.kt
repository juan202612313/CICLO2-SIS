package pe.edu.upeu

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import pe.edu.upeu.configur.AppConfig
import org.springframework.boot.builder.SpringApplicationBuilder
import pe.edu.upeu.servicio.ProductService
import pe.edu.upeu.ui.ProductUI

//Para generar el .jar
//  ./gradlew packageUberJarForCurrentOS
@Composable
@Preview
fun App() {
    var text by remember { mutableStateOf("Hello, World!") }

    MaterialTheme {
        Button(onClick = {
            text = "Hello, Desktop!"
        }) {
            Text(text)
        }
    }
}

/*fun main() = application {
    Window(onCloseRequest = ::exitApplication) {
        App()
    }
}*/

fun main() {
    // Arrancamos Spring Boot dentro del mismo proceso
    val ctx = SpringApplicationBuilder(AppConfig::class.java)
        .headless(false) // Importante para apps gráficas
        .run()

    val productService = ctx.getBean(ProductService::class.java)

    application {
        Window(onCloseRequest = ::exitApplication, title = "Spring + Compose Desktop CRUD") {
            ProductUI(productService)
        }
    }
}
