package com.example.fublesapp

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await

data class User(
    val uid: String = "",
    val username: String = "",
    val email: String = ""
)

class AuthRepository {

    private val auth: FirebaseAuth = Firebase.auth
    private val db = Firebase.firestore

    suspend fun getCurrentUser(): User? {
        val firebaseUser = auth.currentUser ?: return null

        return try {
            val document = db.collection("users").document(firebaseUser.uid).get().await()
            document.toObject(User::class.java)
        } catch (e: Exception) {
            Log.e("AuthRepository", "Error getting user profile", e)
            null
        }
    }

    suspend fun createUser(username: String, email: String, password: String): Boolean {
        return try {
            val authResult = auth.createUserWithEmailAndPassword(email, password).await()
            val firebaseUser = authResult.user

            if (firebaseUser != null) {
                val user = User(
                    uid = firebaseUser.uid,
                    username = username,
                    email = email
                )
                db.collection("users").document(firebaseUser.uid).set(user).await()
                true
            } else {
                false
            }
        } catch (e: Exception) {
            Log.e("AuthRepository", "Error creating user", e)
            false
        }
    }

    suspend fun signInUser(email: String, password: String): Boolean {
        return try {
            auth.signInWithEmailAndPassword(email, password).await()
            true
        } catch (e: Exception) {
            Log.e("AuthRepository", "Error signing in", e)
            false
        }
    }

    fun signOut() {
        auth.signOut()
    }
}