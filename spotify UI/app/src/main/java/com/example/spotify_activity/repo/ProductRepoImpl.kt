package com.example.spotify_activity.repo

import com.example.spotify_activity.model.ProductModel

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class ProductRepoImpl: ProductRepo {
    val database : FirebaseDatabase = FirebaseDatabase.getInstance()
    val ref: DatabaseReference = database.getReference("product")

    override fun createProduct(
        name: String,
        description: String,
        price: Int,
        image: String,
        callback: (Boolean, String) -> Unit
    ) {
        val id = ref.push().key
        if (id == null){
            callback (false,"Could not generate product key")
            return
        }
        val product = ProductModel(
            id = id,
            name = name,
            description = description,
            price = price,
            image = image
        )
        ref.child(id).setValue(product)
            .addOnSuccessListener { callback(true,"Product Added") }
            .addOnFailureListener { callback(false,it.message.toString())}

    }
    override fun updateProduct(
        productId: String,
        model: ProductModel,
        callback: (Boolean, String) -> Unit
    ) {
        ref.child(productId).updateChildren(model.toMap())
            .addOnSuccessListener { callback(true, "Product updated successfully") }
            .addOnFailureListener { callback(false, it.message.toString()) }
    }

    override fun deleteProduct(
        productId: String,
        callback: (Boolean, String) -> Unit
    ) {
        ref.child(productId).removeValue()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    callback(true, "Product deleted successfully")
                } else {
                    callback(false, task.exception?.message ?: "Failed to delete product")
                }
            }
    }

    override fun getProductById(
        productId: String,
        callback: (Boolean, String, ProductModel?) -> Unit
    ) {
        ref.child(productId).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if(snapshot.exists()){
                    val data = snapshot.getValue(ProductModel::class.java)
                    if( data != null){
                        callback(true,"Data fetched successfully",data)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false,"Data not exist",null)
            }
        })
    }

    override fun getAllProduct(
        callback: (Boolean, String, List<ProductModel>?) -> Unit
    ) {
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()){
                    val _allProduct =mutableListOf<ProductModel>()

                    for (data in snapshot.children){
                        val product =data.getValue(ProductModel:: class.java)
                        if (product != null){
                            _allProduct.add(product)
                        }
                    }
                    callback(true,"Data fetched", _allProduct)
                }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false,error.message,null)
            }
        })
    }
}
