package com.example.spotify_activity.view

import android.app.Activity
import android.content.Intent
import android.util.Printer
import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.spotify_activity.R
import com.example.spotify_activity.repo.ProductRepoImpl
import com.example.spotify_activity.viewmodel.ProductViewModel

@Composable
fun HomeScreen(){
    var viewmodel = remember { ProductViewModel(ProductRepoImpl()) }

    LaunchedEffect(Unit) {
        viewmodel.getAllProduct()
    }
    //observeAsState -> comes from live data dependency
    val products = viewmodel.allProducts.observeAsState(initial = emptyList())
    val loading = viewmodel.loading.observeAsState(initial = false)
    val context = LocalContext.current
    val activity = context as Activity
    LazyColumn( modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp)
        .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
        .padding(12.dp)) {
        items(products.value!!.size) {i->
            Text(products.value!![i].name)
            Text(products.value!![i].description)
            Text(products.value!![i].price.toString())

            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End

            ) {
                IconButton (onClick = {
                    val intent = Intent(context, AddProductActivity::class.java)
                    intent.putExtra("productId",products.value!![i].id)
                    activity.startActivity(intent)
                }) {
                    Icon( painterResource(R.drawable.baseline_edit_24),
                        contentDescription = null)
                }
                IconButton(onClick = {
                    viewmodel.deleteProduct(products.value!![i].id) { success, message ->
                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    }
                }) {
                    Icon( painterResource(R.drawable.baseline_delete_24),
                        contentDescription = null)
                }
            }
            }
        }
    }

