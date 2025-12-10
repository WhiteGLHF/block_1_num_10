package com.example.num10

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.random.Random


/*data class Product(
    val id: Int,
    val name: String,
    val price: Int
)
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShoppingCartScreen()
        }
    }
}

@Composable
fun ShoppingCartScreen() {
    var totalSum = 0
    var productSize = 0
    var products by remember  {
        mutableStateOf(
            listOf(
                Product(0, "Товар #1", 100),
                Product(1, "Товар #2", 150),
                Product(2, "Товар #3", 56)
            )
        )
    }
    Column {
        for (product in products) {
            Text(text = product.name + " - " + product.price + " рублей")
            totalSum += product.price
            productSize++
        }
        Spacer(modifier = Modifier.height(10.dp))

        Text(text = "Товаров на сумму: $totalSum рублей")}}

        /*AddProductSection() {
            products = products + Product(
                id = products.size,
                name = "Товар #${products.size + 1}",
                price = Random.nextInt(0, 100)
            )
        }
        RemoveProductSection() {
            products = products.dropLast(1)
        }
    }
}*/
@Composable
fun AddProductSection(totalSum: () -> Unit) {
    // Если сумма заказа больше 500, то показываем сообщение о бесплатной доставке
    if (totalSum > 500) {
        Toast.makeText(LocalContext.current, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
    }
    Button(onClick = {  }) {
        Text(text = "Добавить товар")
    }
}
@Composable
fun RemoveProductSection(productSize: () -> Unit) {
    if (productSize > 0) {
        Button(onClick = {}) {
            Text(text = "Удалить товар")
        }
    }
}*/

data class Cart(
    val products: List<Product>
)

data class Product(
    val id: Int,
    val name: String,
    val price: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShoppingCartScreen()
        }
    }
}
@SuppressLint("MutableCollectionMutableState")
@Composable
fun ShoppingCartScreen() {
    var products by remember {
        mutableStateOf(
            listOf(
                Product(0, "Товар #1", 100),
                Product(1, "Товар #2", 150),
                Product(2, "Товар #3", 56)))
    }
    var totalSum = products.sumOf { it.price }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        products.forEach { product ->
            Text(
                text = "${product.name} — ${product.price} рублей",
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Товаров на сумму: $totalSum рублей",
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {products = products + Product(
            id = products.count(),
            name = "Товар #${products.count() + 1}",
            price = Random.nextInt(0, 100))}) {
            Text(text = "Добавить товар")
        }

        if (totalSum > 500) {
            Toast.makeText(LocalContext.current, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
        }



        if (products.count() > 0) {
            Button(onClick = {products = products.dropLast(1)}) {
                Text(text = "Удалить товар")
            }
        }

    }
}

@Composable
fun RemoveProductSection(productSize: Int) {
    if (productSize > 0) {
        Button(onClick = {}) {
            Text(text = "Удалить товар")
        }
    }
}