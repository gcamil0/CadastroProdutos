package com.gcamil0.cadastroprodutos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(private val productList: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nome: TextView = itemView.findViewById(R.id.tvNome)
        val codigo: TextView = itemView.findViewById(R.id.tvCodigo)
        val preco: TextView = itemView.findViewById(R.id.tvPreco)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]
        holder.nome.text = product.nome
        holder.codigo.text = product.codigo
        holder.preco.text = "R$ %.2f".format(product.preco)
    }

    override fun getItemCount(): Int = productList.size
}
