
package id.antasari.p05.kampuscare

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.android.material.snackbar.Snackbar
import id.antasari.p05.kampuscare.data.repository.LaporanInput
import id.antasari.p05.kampuscare.databinding.ActivityFormBinding
import id.antasari.p05.kampuscare.viewmodel.LaporanViewModel
import id.antasari.p05.kampuscare.viewmodel.LaporanViewModelFactory
import kotlinx.coroutines.launch

class FormActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ID = "laporan_id"
    }

    private lateinit var binding: ActivityFormBinding
    private lateinit var viewModel: LaporanViewModel

    private var id: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Log.d("KampusCare", "FormActivity onCreate")

        binding = ActivityFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(
            this,
            LaporanViewModelFactory(this)
        )[LaporanViewModel::class.java]

        id = intent.getLongExtra(EXTRA_ID, 0L)

        val kategori = listOf(
            "Pilih kategori",
            "Penerangan",
            "Kebersihan",
            "Perabot",
            "Jaringan",
            "Lainnya"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            kategori
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        binding.spinnerKategori.adapter = adapter

        if (id != 0L) {
            muatLaporan()
        }

        binding.btnSimpan.setOnClickListener {
            simpanLaporan()
        }

        binding.btnBatal.setOnClickListener {
            finish()
        }
    }

    private fun muatLaporan() {

        lifecycleScope.launch {

            val laporan = viewModel.get(id)

            if (laporan == null) {

                Snackbar.make(
                    binding.root,
                    "Laporan tidak ditemukan",
                    Snackbar.LENGTH_LONG
                ).show()

                finish()

            } else {

                binding.etJudul.setText(laporan.judul)

                binding.etLokasi.setText(laporan.lokasi)

                binding.etDeskripsi.setText(
                    laporan.deskripsi
                )

                val adapter =
                    binding.spinnerKategori.adapter
                            as ArrayAdapter<String>

                val posisi =
                    adapter.getPosition(laporan.kategori)

                if (posisi >= 0) {
                    binding.spinnerKategori
                        .setSelection(posisi)
                }
            }
        }
    }

    private fun simpanLaporan() {

        val input = LaporanInput(
            judul = binding.etJudul.text
                .toString(),

            kategori = binding.spinnerKategori
                .selectedItem.toString(),

            lokasi = binding.etLokasi.text
                .toString(),

            deskripsi = binding.etDeskripsi.text
                .toString()
        )

        val errors = viewModelError(input)

        binding.tilJudul.error = errors["judul"]

        binding.tilLokasi.error = errors["lokasi"]

        binding.tilDeskripsi.error =
            errors["deskripsi"]

        binding.tvKategoriError.text =
            errors["kategori"] ?: ""

        if (errors.isNotEmpty()) {
            return
        }

        binding.btnSimpan.isEnabled = false

        lifecycleScope.launch {

            try {

                viewModel.simpan(id, input)

                Snackbar.make(
                    binding.root,
                    "Laporan berhasil disimpan",
                    Snackbar.LENGTH_SHORT
                ).show()

                setResult(RESULT_OK)
                finish()

            } catch (e: Exception) {

                Snackbar.make(
                    binding.root,
                    e.message ?: "Gagal menyimpan laporan",
                    Snackbar.LENGTH_LONG
                ).show()

                binding.btnSimpan.isEnabled = true
            }
        }
    }

    private fun viewModelError(
        input: LaporanInput
    ): Map<String, String> {

        val errors = mutableMapOf<String, String>()

        if (input.judul.trim().length !in 5..100) {
            errors["judul"] =
                "Judul harus 5–100 karakter."
        }

        if (input.kategori == "Pilih kategori" ||
            input.kategori.isBlank()) {
            errors["kategori"] =
                "Pilih kategori."
        }

        if (input.lokasi.trim().length !in 3..80) {
            errors["lokasi"] =
                "Lokasi harus 3–80 karakter."
        }

        if (input.deskripsi.trim().length !in 20..500) {
            errors["deskripsi"] =
                "Deskripsi harus 20–500 karakter."
        }

        return errors
    }

    override fun onStart() {
        super.onStart()
        Log.d("KampusCare", "FormActivity onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("KampusCare", "FormActivity onResume")
    }

    override fun onPause() {
        Log.d("KampusCare", "FormActivity onPause")
        super.onPause()
    }

    override fun onStop() {
        Log.d("KampusCare", "FormActivity onStop")
        super.onStop()
    }

    override fun onDestroy() {
        Log.d("KampusCare", "FormActivity onDestroy")
        super.onDestroy()
    }
}
