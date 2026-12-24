package com.example.spotify_activity.view

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.spotify_activity.R
import com.example.spotify_activity.model.ProductModel
import com.example.spotify_activity.repo.ImageRepoImpl
import com.example.spotify_activity.repo.ProductRepoImpl
import com.example.spotify_activity.utils.ImageUtils
import com.example.spotify_activity.viewmodel.ImageViewModel
import com.example.spotify_activity.viewmodel.ProductViewModel

class AddProductActivity : ComponentActivity() {
    private lateinit var imageUtils: ImageUtils
    private var selectedImageUri by mutableStateOf<Uri?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        imageUtils = ImageUtils(this, this)
        imageUtils.registerLaunchers { uri ->
            selectedImageUri = uri
        }
        setContent {
            AddProductBody(
                selectedImageUri = selectedImageUri,
                onPickImage = { imageUtils.launchImagePicker() }
            )
        }
    }
}

@Composable
fun AddProductBody(
    selectedImageUri: Uri? = null,
    onPickImage: () -> Unit = {}
) {
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }

    val productViewModel = remember { ProductViewModel(ProductRepoImpl()) }
    val imageViewModel = remember { ImageViewModel(ImageRepoImpl()) }

    val context = LocalContext.current
    val activity = context as? Activity
    val productId: String? = activity?.intent?.getStringExtra("productId")

    val product = productViewModel.products.observeAsState(initial = null)

    LaunchedEffect(productId) {
        if (productId != null) {
            productViewModel.getProductById(productId)
        }
    }

    LaunchedEffect(product.value) {
        product.value?.let {
            name = it.name
            price = it.price.toString()
            desc = it.description
            imageUrl = it.image
        }
    }

    Scaffold { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.White)
        ) {
            item {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = if (productId == null) "Add Product" else "Update Product",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, Color.Gray, RoundedCornerShape(12.dp))
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        ) {
                            onPickImage()
                        },
                    contentAlignment = Alignment.Center
                ) {
                    if (selectedImageUri != null) {
                        AsyncImage(
                            model = selectedImageUri,
                            contentDescription = "Selected Image",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else if (imageUrl.isNotEmpty()) {
                        AsyncImage(
                            model = imageUrl,
                            contentDescription = "Product Image",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.baseline_add_24),
                                contentDescription = "Add Image",
                                modifier = Modifier.size(48.dp),
                                tint = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Tap to select product image", color = Color.Gray)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedButton(
                    onClick = { onPickImage() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Text("Select Image from Gallery")
                }

                Spacer(modifier = Modifier.height(20.dp))

                ProductField(value = name, hint = "product name") { name = it }
                Spacer(modifier = Modifier.height(20.dp))

                ProductField(value = price, hint = "Rs 20") { price = it }
                Spacer(modifier = Modifier.height(20.dp))

                ProductField(value = desc, hint = "product description") { desc = it }
                Spacer(modifier = Modifier.height(20.dp))

                ElevatedButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    onClick = {
                        val saveProduct: (String) -> Unit = { finalImageUrl ->
                            val callback: (Boolean, String) -> Unit = { success, message ->
                                Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                                if (success) {
                                    activity?.finish()
                                }
                            }

                            val priceInt = price.toIntOrNull() ?: 0
                            if (productId == null) {
                                val model = ProductModel(
                                    id = "",
                                    name = name,
                                    price = priceInt,
                                    description = desc,
                                    image = finalImageUrl
                                )
                                productViewModel.addProduct(model, callback)
                            } else {
                                val model = ProductModel(
                                    id = productId,
                                    name = name,
                                    price = priceInt,
                                    description = desc,
                                    image = finalImageUrl
                                )
                                productViewModel.editProduct(productId, model, callback)
                            }
                        }

                        if (selectedImageUri != null) {
                            Toast.makeText(context, "Uploading image...", Toast.LENGTH_SHORT).show()
                            imageViewModel.uploadImage(context, selectedImageUri) { uploadedUrl ->
                                if (uploadedUrl != null) {
                                    saveProduct(uploadedUrl)
                                } else {
                                    Toast.makeText(context, "Image upload failed", Toast.LENGTH_SHORT).show()
                                }
                            }
                        } else {
                            saveProduct(imageUrl)
                        }
                    }
                ) {
                    Text(if (productId == null) "Add Product" else "Update Product")
                }
            }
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
