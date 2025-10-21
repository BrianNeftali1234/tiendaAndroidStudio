package com.example.tienda

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.tienda.adapter.ProductoAdapter
import com.example.tienda.viewmodel.ProductoViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: ProductoViewModel
    private lateinit var adapter: ProductoAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvError: TextView
    private lateinit var btnRefresh: Button
    private lateinit var swipeRefreshLayout: SwipeRefreshLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupViewModel()
        setupRecyclerView()
        setupListeners()
        loadData()
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerViewProductos)
        progressBar = findViewById(R.id.progressBar)
        tvError = findViewById(R.id.tvError)
        btnRefresh = findViewById(R.id.btnRefresh)
        swipeRefreshLayout = findViewById(R.id.swipeRefreshLayout)
    }

    private fun setupViewModel() {
        viewModel = ViewModelProvider(this)[ProductoViewModel::class.java]

        viewModel.productos.observe(this) { productos ->
            productos?.let {
                adapter.actualizarProductos(it)
                tvError.visibility = TextView.GONE
            }
        }

        viewModel.isLoading.observe(this) { isLoading ->
            progressBar.visibility = if (isLoading) ProgressBar.VISIBLE else ProgressBar.GONE
            swipeRefreshLayout.isRefreshing = isLoading
        }

        viewModel.error.observe(this) { error ->
            error?.takeIf { it.isNotEmpty() }?.let {
                tvError.text = it
                tvError.visibility = TextView.VISIBLE
            }
        }
    }

    private fun setupRecyclerView() {
        adapter = ProductoAdapter()
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun setupListeners() {
        btnRefresh.setOnClickListener {
            loadData()
        }

        swipeRefreshLayout.setOnRefreshListener {
            loadData()
        }
    }

    private fun loadData() {
        viewModel.obtenerProductos()
    }
}