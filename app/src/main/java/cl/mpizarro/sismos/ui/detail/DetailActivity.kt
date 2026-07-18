package cl.mpizarro.sismos.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import cl.mpizarro.sismos.R
import cl.mpizarro.sismos.data.model.Sismo
import cl.mpizarro.sismos.databinding.ActivityDetailBinding
import cl.mpizarro.sismos.util.categoriaMagnitud
import cl.mpizarro.sismos.util.colorMagnitud
import cl.mpizarro.sismos.util.fechaLegible
import cl.mpizarro.sismos.util.informeUrlHttps
import cl.mpizarro.sismos.util.mapaUrlHttps
import coil.load

/** Detalle de un sismo: datos completos + mapa oficial de sismologia.cl. */
class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_SISMO = "extra_sismo"
    }

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sismo = obtenerSismoDelIntent() ?: run { finish(); return }

        binding.toolbar.setNavigationOnClickListener { finish() }
        mostrarDetalle(sismo)
    }

    @Suppress("DEPRECATION")
    private fun obtenerSismoDelIntent(): Sismo? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra(EXTRA_SISMO, Sismo::class.java)
        } else {
            intent.getSerializableExtra(EXTRA_SISMO) as? Sismo
        }

    private fun mostrarDetalle(sismo: Sismo) = with(binding) {
        tvMagnitud.text = String.format("%.1f", sismo.magnitude.value)
        tvMagnitud.background.setTint(
            ContextCompat.getColor(this@DetailActivity, sismo.colorMagnitud())
        )
        tvCategoria.setText(sismo.categoriaMagnitud())
        tvUnidad.text = getString(R.string.unidad_medida, sismo.magnitude.measureUnit)

        tvReferencia.text = sismo.geoReference
        tvFecha.text = sismo.fechaLegible()
        tvProfundidad.text = getString(R.string.profundidad_km, sismo.depth)
        tvCoordenadas.text = getString(
            R.string.coordenadas, sismo.latitude, sismo.longitude
        )

        // Mapa oficial del informe sísmico (CSN / sismologia.cl)
        ivMapa.load(sismo.mapaUrlHttps()) {
            crossfade(true)
            placeholder(R.drawable.bg_mapa_placeholder)
            error(R.drawable.bg_mapa_placeholder)
        }

        btnInforme.setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(sismo.informeUrlHttps())))
        }
    }
}
