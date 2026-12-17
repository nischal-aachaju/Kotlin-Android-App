package com.example.spotify_activity.view

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.spotify_activity.model.ProductModel
import com.example.spotify_activity.repo.ProductRepoImpl
import com.example.spotify_activity.viewmodel.ProductViewModel

class AddProductActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AddProductBody()
        }
    }
}

@Composable
fun AddProductBody() {

    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }

    val productViewModel = remember { ProductViewModel(ProductRepoImpl()) }

    val context = LocalContext.current
    val activity = context as? Activity          // safe cast, so Preview doesn't crash
    val productId: String? = activity?.intent?.getStringExtra("productId")

    val product = productViewModel.products.observeAsState(initial = null)

    // 1) fetch once
    LaunchedEffect(productId) {
        if (productId != null) {
            productViewModel.getProductById(productId)
        }
    }

    // 2) fill the fields when the product arrives
    LaunchedEffect(product.value) {
        product.value?.let {
            name = it.name
            price = it.price.toString()
            desc = it.description
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Spacer(modifier = Modifier.height(100.dp))

        ProductField(value = name, hint = "product name") { name = it }
        Spacer(modifier = Modifier.height(20.dp))

        ProductField(value = price, hint = "Rs 20") { price = it }
        Spacer(modifier = Modifier.height(20.dp))

        ProductField(value = desc, hint = "product description") { desc = it }
        Spacer(modifier = Modifier.height(20.dp))

        ElevatedButton(
            modifier = Modifier.padding(horizontal = 20.dp),
            onClick = {
                val callback: (Boolean, String) -> Unit = { success, message ->
                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    if (success) {
                        activity?.finish()
                    }
                }

                val priceInt = price.toIntOrNull() ?: 0
                if (productId == null) {
                    // add
                    val model = ProductModel(id = "", name = name, price = priceInt, description = desc)
                    productViewModel.addProduct(model, callback)
                } else {
                    // update (instance, not class name)
                    val model = ProductModel(id = productId, name = name, price = priceInt, description = desc)
                    productViewModel.editProduct(productId, model, callback)
                }
            }
        ) {
            Text(if (productId == null) "Add Product" else "Update Product")
        }
    }
}

@Composable
private fun ProductField(
    value: String,
    hint: String,
    onChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        placeholder = { Text(hint) },
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color.Blue.copy(alpha = 0.1f),
            focusedContainerColor = Color.Blue.copy(alpha = 0.1f),
            focusedIndicatorColor = Color.Blue,
            unfocusedIndicatorColor = Color.Transparent
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    )
}

@Preview
@Composable
fun AddProductPreview() {
    AddProductBody()
}