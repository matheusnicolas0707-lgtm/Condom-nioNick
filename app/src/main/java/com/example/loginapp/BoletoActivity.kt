package com.example.loginapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BoletoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_boleto)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val boletos = listOf(
            Boleto(titulo = "Taxa Condominio Maio", valor = "R$ 1500", vencimento = "18/05/2026"),
            Boleto(titulo = "Taxa Condominio Maio", valor = "R$ 1200", vencimento = "19/05/2026"),
            Boleto(titulo = "Taxa Condominio Maio", valor = "R$ 1600", vencimento = "20/05/2026"),
        )
        val rc = findViewById<RecyclerView>(R.id.RecycleViewBoleto)
        rc.layoutManager = LinearLayoutManager(this)
        rc.adapter = BoletoAdapter(boletos)
    }
}