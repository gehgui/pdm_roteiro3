package com.example.pdm_roteiro3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val bt: Button = findViewById<Button>(R.id.buttonEnviar)
        val nome: EditText = findViewById<EditText>(R.id.editTextNome)
        val senha: EditText = findViewById<EditText>(R.id.editTextSenha)
        val txtMsg: TextView = findViewById<TextView>(R.id.textViewMsg)
        val img: ImageView = findViewById<ImageView>(R.id.imageViewLogin)

        val name: String = "Geraldo"
        val password: String = "123"

        bt.setOnClickListener {
            if(nome.text.toString() == name && senha.text.toString() == password){
                val msg: String = nome.text.toString()
                txtMsg.text = "Olá, $msg"
                img.setImageResource(R.drawable.perfil)
            }
            else{
                txtMsg.text = "Senha ou usuário incorretos"
                img.setImageResource(R.drawable.erro)
            }
        }
    }
}