package com.example.login

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.sql.Connection
import java.sql.PreparedStatement
import java.sql.ResultSet
import java.sql.SQLException
import com.example.login.ConnectionClass
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class LoginActivity : AppCompatActivity() {
    private lateinit var connectionClass: ConnectionClass
    private lateinit var conn: Connection
    private lateinit var name: String
    private lateinit var str: String
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.lll)
        connectionClass = ConnectionClass()
        connect()
    }
    private fun connect() {
        var executorService: ExecutorService = Executors.newSingleThreadExecutor()
        executorService.execute {
            try {
                conn = connectionClass.COON() ?: throw RuntimeException("Erro de conexao, sem internet")
                str = "Deu certo"
            } catch (e: Exception) {
                throw RuntimeException(e)
            }

            runOnUiThread {
                try {
                    Thread.sleep(1000)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }
                Toast.makeText(this@LoginActivity, str, Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun login(view: View) {
        val email: EditText = findViewById(R.id.editTextTextEmailAddress)
        val password: EditText = findViewById(R.id.editTextTextPassword)
        val executorService: ExecutorService = Executors.newSingleThreadExecutor()
        executorService.execute {
            try {
                conn = connectionClass.COON() ?: throw RuntimeException("Erro de conexão, sem internet")
                val query = "SELECT * FROM users WHERE email = ? AND password = ?"
                val pstmt: PreparedStatement = conn.prepareStatement(query).apply {
                    setString(1, email.text.toString())
                    setString(2, password.text.toString())
                }
                val rss: ResultSet = pstmt.executeQuery()
                if (rss.next()) {
                    // Usuário encontrado
                    runOnUiThread {
                        Toast.makeText(this@LoginActivity, "Login bem-sucedido", Toast.LENGTH_SHORT).show()
                        val intent = Intent(this, MainMenuActivity::class.java)
                        startActivity(intent)
                        finish()
                    }
                } else {
                    // Usuário não encontrado
                    runOnUiThread {
                        Toast.makeText(this@LoginActivity, "Email ou senha incorretos", Toast.LENGTH_SHORT).show()
                    }
                }
                rss.close()
                pstmt.close()
            } catch (e: SQLException) {
                e.printStackTrace()
                runOnUiThread {
                    Toast.makeText(this@LoginActivity, "Erro de conexão de conexao com o banco de dados", Toast.LENGTH_SHORT).show()
                }
            } finally {
                try {
                    if (!conn.isClosed) {
                        conn.close()
                    }
                } catch (e: SQLException) {
                    e.printStackTrace()
                }
            }
        }
    }

}