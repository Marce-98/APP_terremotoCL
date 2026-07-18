package cl.mpizarro.sismos.ui.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import cl.mpizarro.sismos.R
import cl.mpizarro.sismos.data.model.Sismo
import cl.mpizarro.sismos.databinding.ItemSismoBinding
import cl.mpizarro.sismos.util.colorMagnitud
import cl.mpizarro.sismos.util.fechaLegible

/** Adaptador de la lista de sismos con DiffUtil para refrescos eficientes. */
class SismoAdapter(
    private val onClick: (Sismo) -> Unit
) : ListAdapter<Sismo, SismoAdapter.SismoViewHolder>(Diff) {

    object Diff : DiffUtil.ItemCallback<Sismo>() {
        override fun areItemsTheSame(oldItem: Sismo, newItem: Sismo) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Sismo, newItem: Sismo) = oldItem == newItem
    }

    inner class SismoViewHolder(private val binding: ItemSismoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(sismo: Sismo) = with(binding) {
            val contexto = root.context

            tvMagnitud.text = String.format("%.1f", sismo.magnitude.value)
            tvMagnitud.background.setTint(
                ContextCompat.getColor(contexto, sismo.colorMagnitud())
            )
            tvReferencia.text = sismo.geoReference
            tvFecha.text = sismo.fechaLegible()
            tvProfundidad.text =
                contexto.getString(R.string.profundidad_km, sismo.depth)

            root.setOnClickListener { onClick(sismo) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SismoViewHolder {
        val binding = ItemSismoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return SismoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SismoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
