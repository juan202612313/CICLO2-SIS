package pe.edu.upeu.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pe.edu.upeu.modelo.Product
import pe.edu.upeu.servicio.ProductService

@Composable
fun ProductUI(service: ProductService) {
    var products by remember { mutableStateOf(service.listAll()) }
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        Text("CRUD Productos", style = MaterialTheme.typography.subtitle2)
        Spacer(Modifier.height(8.dp))

        Row {
            StyledTextField(
                value = name,
                onValueChange = { name = it },
                placeholder = "Nombre",
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            StyledTextField(
                value = price,
                onValueChange = { price = it },
                placeholder = "Precio",
                modifier = Modifier.width(100.dp)
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                service.save(Product(name = name, price = price.toDoubleOrNull() ?: 0.0))
                products = service.listAll()
                name = ""
                price = ""
            }) {
                Text("Guardar")
            }
        }

        Spacer(Modifier.height(16.dp))

        products.forEach { product ->
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("${product.id} - ${product.name} - ${product.price}")
                Button(onClick = {
                    service.delete(product.id)
                    products = service.listAll()
                }) { Text("Eliminar") }
            }
        }
    }
}

@Composable
fun StyledTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        textStyle = TextStyle(color = Color.Black, fontSize = 14.sp),
        modifier = modifier,
        decorationBox = { innerTextField ->
            Box(
                Modifier
                    .border(1.dp, Color.Gray, RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 6.dp)
                    .fillMaxWidth()
            ) {
                if (value.isEmpty()) {
                    Text(
                        text = placeholder,
                        style = TextStyle(color = Color.Gray, fontSize = 14.sp)
                    )
                }
                innerTextField()
            }
        }
    )
}
