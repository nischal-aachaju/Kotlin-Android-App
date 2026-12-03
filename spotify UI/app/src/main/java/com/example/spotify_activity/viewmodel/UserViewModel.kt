package com.example.spotify_activity.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.spotify_activity.model.UserModel
import com.example.spotify_activity.repo.UserRepo

class UserViewModel(val userRepo: UserRepo): ViewModel() {
    private  val _loading = MutableLiveData<Boolean>();
    val loading : MutableLiveData<Boolean> get()= _loading

    private  val _users = MutableLiveData<UserModel?>()
    val users: MutableLiveData<UserModel?> get() = _users

    private  val _allUsers = MutableLiveData<List<UserModel>?>()
    val allUser : MutableLiveData<List<UserModel>?> get() =_allUsers

    fun login(email: String, password: String,callback:(Boolean,String)->Unit) {
        _loading.postValue(true)

        try {
            userRepo.login(email,password){
                    success,msg-> callback(success,msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }
    fun register(email:String, password: String, callback: (Boolean, String,String) -> Unit) {
        _loading.postValue(true)

        try {
            userRepo.register(email,password){
                    success,msg,userID-> callback(success,msg,userID)
            }
        } finally {
            _loading.postValue(false)
        }
    }
    fun forgotPassword (email: String,callback: (Boolean, String) -> Unit) {}
    fun addUserToDatabase(id: String , model: UserModel,callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)

        try {
            userRepo.addUserToDatabase(id, model ){
                    success,msg-> callback(success,msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }
    fun editProfile(userId: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)

        try {
            userRepo.editProfile( userId,model){
                    success,msg-> callback(success,msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }
    fun deleteUser(userId: String, callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)

        try {
            userRepo.deleteUser(userId){
                    success,msg-> callback(success,msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }
    fun getUserById(id: String,callback: (Boolean, String, UserModel?) -> Unit) {

        try {
            userRepo.getUserById(id){
                    success,msg,userModel-> callback(success,msg,userModel)
            }
        } finally {
            _loading.postValue(false)
        }
    }
    fun getAllUser(callback: (Boolean, String, List<UserModel>?) -> Unit) {

        try {
            userRepo.getAllUser {
                    success,msg,data-> callback(success,msg,data)
            }
        } finally {
            _loading.postValue(false)
        }
    }
    fun logout(callback: (Boolean, String) -> Unit) {

        try {
            userRepo.logout( ){
                    success,msg-> callback(success,msg)
            }
        } finally {
            _loading.postValue(false)
        }
    }
}