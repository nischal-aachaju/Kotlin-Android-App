package com.example.spotify_activity.repo

import com.example.spotify_activity.model.ProductModel
import javax.security.auth.callback.Callback

interface ProductRepo {
    fun createProduct (name: String, description:String,price: Int,callback: (Boolean, String)-> Unit);
    fun updateProduct (productId : String,model: ProductModel,callback: (Boolean, String) -> Unit);
    fun deleteProduct (productId: String,callback: (Boolean, String) -> Unit);
    fun getProductById (productId: String,callback: (Boolean, String, ProductModel?) -> Unit);
    fun getAllProduct (callback: (Boolean, String, List<ProductModel>?) -> Unit);

}