package com.example.spotify_activity.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.spotify_activity.model.UserModel
import com.example.spotify_activity.repo.UserRepo

class UserViewModel(val userRepo: UserRepo) : ViewModel() {
    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    private val _users = MutableLiveData<UserModel?>()
    val users: MutableLiveData<UserModel?> get() = _users

    private val _allUsers = MutableLiveData<List<UserModel>?>()
    val allUser: MutableLiveData<List<UserModel>?> get() = _allUsers

    fun login(email: String, password: String, callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)
        userRepo.login(email, password) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun register(email: String, password: String, callback: (Boolean, String, String) -> Unit) {
        _loading.postValue(true)
        userRepo.register(email, password) { success, msg, userID ->
            _loading.postValue(false)
            callback(success, msg, userID)
        }
    }

    fun forgotPassword(email: String, callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)
        userRepo.forgotPassword(email) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun addUserToDatabase(id: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)
        userRepo.addUserToDatabase(id, model) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun editProfile(userId: String, model: UserModel, callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)
        userRepo.editProfile(userId, model) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun deleteUser(userId: String, callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)
        userRepo.deleteUser(userId) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun getUserById(id: String) {
        _loading.postValue(true)
        userRepo.getUserById(id) { success, msg, user ->
            _loading.postValue(false)
            _users.postValue(user)
        }
    }

    fun getAllUser() {
        _loading.postValue(true)
        userRepo.getAllUser { success, msg, user ->
            _loading.postValue(false)
            _allUsers.postValue(user)
        }
    }

    fun logout(callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)
        userRepo.logout { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }
}
