
package id.antasari.p05.kampuscare.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import id.antasari.p05.kampuscare.data.lokal.Laporan
import id.antasari.p05.kampuscare.databinding.ItemLaporanBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class LaporanAdapter(
    private val onClick: (Laporan) -> Unit
) : ListAdapter<Laporan, LaporanAdapter.ViewHolder>(DIFF) {

    companion object {

        val DIFF = object : DiffUtil.ItemCallback<Laporan>() {

            override fun areItemsTheSame(
                oldItem: Laporan,
                newItem: Laporan
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: Laporan,
                newItem: Laporan
            ): Boolean {
                return oldItem == newItem
            }
        }
    }

    class ViewHolder(
        val binding: ItemLaporanBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding = ItemLaporanBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val item = getItem(position)

        holder.binding.tvJudul.text = item.judul
        holder.binding.tvKategori.text = item.kategori
        holder.binding.tvLokasi.text = item.lokasi

        holder.binding.tvWaktu.text =
            SimpleDateFormat(
                "dd MMM yyyy, HH:mm",
                Locale("id", "ID")
            ).format(Date(item.waktuDibuat))

        holder.binding.root.setOnClickListener {
            onClick(item)
        }
    }
}
