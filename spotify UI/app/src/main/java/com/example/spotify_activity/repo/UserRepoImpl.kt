package com.example.spotify_activity.repo

import com.example.spotify_activity.model.UserModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.getValue

class UserRepoImpl: UserRepo {

    val auth : FirebaseAuth = FirebaseAuth.getInstance()
    val database : FirebaseDatabase= FirebaseDatabase.getInstance()
    val ref: DatabaseReference=
        database.getReference("users")
    override fun login(
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    ) {
       auth.signInWithEmailAndPassword(email, password)
        .addOnCompleteListener {
            if (it.isSuccessful){
                callback(true,"Login successfully")
            }else {
                callback(false,"${it.exception}")
            }
        }
    }

    override fun register(
        email: String,
        password: String,
        callback: (Boolean, String, String) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful){
                    callback(true,"Registered successfully","${auth.currentUser?.uid}")
                }
                else{
                    callback(false,"${it.exception}","")
                }
            }
    }

    override fun forgotPassword(
        email: String,
        callback: (Boolean, String) -> Unit
    ) {
        auth.sendPasswordResetEmail(email).addOnCompleteListener {
            if(it.isSuccessful){
                callback(true,"Email send to $email")
            }else {
                callback(false,"${it.exception}")
            }
        }
    }

    override fun addUserToDatabase(
        id: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        ref.child(id ).setValue(model)
            .addOnCompleteListener {
            if (it.isSuccessful){
                callback(true,"User added successfully")
            }else {
                callback(false,"${it.exception}")
            }
            }
    }

    override fun editProfile(
        userId: String,
        model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        ref.child(userId).updateChildren(model.toMap())
    }

    override fun deleteUser(
        userId: String,
        callback: (Boolean, String) -> Unit
    ) {
        ref.child(userId).removeValue().addOnCompleteListener {
            if (it.isSuccessful){
                callback(true,"User deleted successfully")
            }else {
                callback(false,"${it.exception}")
            }
        }
    }

    override fun getUserById(
        id: String,
        callback: (Boolean, String, UserModel?) -> Unit
    ) {
        ref.child((id)).addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (snapshot.exists()){
                    val user= snapshot.getValue(UserModel::class.java)
                    if (user !=null){
                        callback(true,"Data featch",user   )
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false,error.message,null)
            }
        })
    }
    override fun getAllUser(callback: (Boolean, String, List<UserModel>?) -> Unit) {
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()){
                        var _allusers=mutableListOf<UserModel>()
                        for (data in snapshot.children){
                            val user=data.getValue(UserModel::class.java)
                           if (user !=null){
                               _allusers.add(user);
                           }
                        }
                        callback (true,"Data feached",_allusers)
                    }
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false,error.message,null)
            }
        })
    }

    override fun logout(callback: (Boolean, String) -> Unit) {
    try {
        auth.signOut();
        callback(true,"Logout sccessful")
    }catch (e: Exception){
        callback(false,"${e.message}")
    }
    }
}