package cl.mpizarro.sismos.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import cl.mpizarro.sismos.R
import cl.mpizarro.sismos.databinding.ActivityMainBinding
import cl.mpizarro.sismos.ui.detail.DetailActivity
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: SismosViewModel by viewModels()

    private val adapter = SismoAdapter { sismo ->
        startActivity(
            Intent(this, DetailActivity::class.java)
                .putExtra(DetailActivity.EXTRA_SISMO, sismo)
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarLista()
        configurarFiltros()
        observarEstado()

        binding.swipeRefresh.setOnRefreshListener { viewModel.cargarSismos() }
        binding.btnReintentar.setOnClickListener { viewModel.cargarSismos() }
    }

    private fun configurarLista() {
        binding.rvSismos.layoutManager = LinearLayoutManager(this)
        binding.rvSismos.adapter = adapter
    }

    private fun configurarFiltros() {
        binding.chipsFiltro.setOnCheckedStateChangeListener { _, checkedIds ->
            val minima = when (checkedIds.firstOrNull()) {
                R.id.chip4 -> 4.0
                R.id.chip5 -> 5.0
                R.id.chip6 -> 6.0
                else -> 0.0
            }
            viewModel.filtrarPorMagnitud(minima)
        }
    }

    private fun observarEstado() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { estado -> renderizar(estado) }
            }
        }
    }

    private fun renderizar(estado: SismosUiState) {
        // El spinner del swipe solo se muestra si él mismo inició la recarga.
        if (estado !is SismosUiState.Cargando) binding.swipeRefresh.isRefreshing = false

        binding.progreso.isVisible =
            estado is SismosUiState.Cargando && !binding.swipeRefresh.isRefreshing
        binding.grupoError.isVisible = estado is SismosUiState.Error
        binding.rvSismos.isVisible = estado is SismosUiState.Exito

        when (estado) {
            is SismosUiState.Exito -> {
                adapter.submitList(estado.sismos)
                binding.tvVacio.isVisible = estado.sismos.isEmpty()
            }
            is SismosUiState.Error -> {
                binding.tvErrorMensaje.setText(
                    if (estado.esProblemaDeRed) R.string.error_red
                    else R.string.error_generico
                )
                binding.tvVacio.visibility = View.GONE
            }
            SismosUiState.Cargando -> binding.tvVacio.visibility = View.GONE
        }
    }
}
