package com.example.login

import android.util.Log
import java.sql.Connection
import java.sql.DriverManager
import java.util.Objects

class ConnectionClass {
    companion object {
        private const val db = "quizapp"
        private const val ip = "167.71.111.123"
        private const val port = "3306"
        private const val user = "sbcdata"
        private const val password = "hXQWpb4cV53x9m@+g}fY8?"
    }

    fun COON(): Connection? {
        var conn: Connection? = null
        try {
            Class.forName("com.mysql.jdbc.Driver")
            val connectionString = "jdbc:mysql://$ip:$port/$db"
            conn = DriverManager.getConnection(connectionString, user, password)
        } catch (e: Exception) {
            Log.e("Erro", Objects.requireNonNull(e.message).toString())
        }
        return conn
    }
}