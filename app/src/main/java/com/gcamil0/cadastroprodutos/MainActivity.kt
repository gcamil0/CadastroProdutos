package com.gcamil0.cadastroprodutos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNome: EditText
    private lateinit var etCodigo: EditText
    private lateinit var etPreco: EditText
    private lateinit var etQuantidade: EditText
    private lateinit var btnSalvar: Button
    private lateinit var btnVerProdutos: Button
    private lateinit var db: ProductDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNome = findViewById(R.id.etNome)
        etCodigo = findViewById(R.id.etCodigo)
        etPreco = findViewById(R.id.etPreco)
        etQuantidade = findViewById(R.id.etQuantidade)
        btnSalvar = findViewById(R.id.btnSalvar)
        btnVerProdutos = findViewById(R.id.btnVerProdutos)

        db = ProductDatabase.getDatabase(this)

        btnSalvar.setOnClickListener {
            salvarProduto()
        }

        btnVerProdutos.setOnClickListener {
            startActivity(Intent(this, ListActivity::class.java))
        }
    }

    private fun salvarProduto() {
        val nome = etNome.text.toString().trim()
        val codigo = etCodigo.text.toString().trim()
        val precoStr = etPreco.text.toString().trim()
        val quantidadeStr = etQuantidade.text.toString().trim()

        if (nome.isEmpty() || codigo.isEmpty() || precoStr.isEmpty() || quantidadeStr.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            return
        }

        val preco = precoStr.toDoubleOrNull()
        val quantidade = quantidadeStr.toIntOrNull()

        if (preco == null || preco <= 0 || !Regex("^\\d+(\\.\\d{1,2})?$").matches(precoStr)) {
            Toast.makeText(this, "Preço inválido", Toast.LENGTH_SHORT).show()
            return
        }

        if (quantidade == null || quantidade <= 0) {
            Toast.makeText(this, "Quantidade inválida", Toast.LENGTH_SHORT).show()
            return
        }

        val product = Product(nome = nome, codigo = codigo, preco = preco, quantidade = quantidade)
        db.productDao().insert(product)

        Toast.makeText(this, "Produto salvo com sucesso!", Toast.LENGTH_SHORT).show()
        limparCampos()
    }

    private fun limparCampos() {
        etNome.text.clear()
        etCodigo.text.clear()
        etPreco.text.clear()
        etQuantidade.text.clear()
    }
}
