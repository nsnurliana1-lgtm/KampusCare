
package id.antasari.p05.kampuscare

import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.Lifecycle
import id.antasari.p05.kampuscare.viewmodel.LaporanViewModel
import id.antasari.p05.kampuscare.viewmodel.LaporanViewModelFactory
import kotlinx.coroutines.launch

class ListActivity : AppCompatActivity() {

    private lateinit var container: LinearLayout
    private lateinit var viewModel: LaporanViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        viewModel = ViewModelProvider(
            this,
            LaporanViewModelFactory(this)
        )[LaporanViewModel::class.java]

        val scrollView = ScrollView(this)

        container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }

        scrollView.addView(container)
        setContentView(scrollView)

        tampilkanLaporan()
    }

    private fun tampilkanLaporan() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.daftar.collect { daftar ->

                    container.removeAllViews()

                    val judulHalaman = TextView(this@ListActivity).apply {
                        text = "Daftar Laporan KampusCare"
                        textSize = 24f
                        gravity = Gravity.CENTER
                        setPadding(0, 0, 0, 32)
                    }

                    container.addView(judulHalaman)

                    if (daftar.isEmpty()) {
                        val kosong = TextView(this@ListActivity).apply {
                            text = "Belum ada laporan yang tersimpan."
                            textSize = 18f
                            gravity = Gravity.CENTER
                            setPadding(0, 40, 0, 40)
                        }

                        container.addView(kosong)
                    } else {
                        daftar.forEach { laporan ->

                            val kartu = LinearLayout(this@ListActivity).apply {
                                orientation = LinearLayout.VERTICAL
                                setPadding(24, 24, 24, 24)
                            }

                            val isi = TextView(this@ListActivity).apply {
                                text = """
                                    Judul: ${laporan.judul}
                                    Kategori: ${laporan.kategori}
                                    Lokasi: ${laporan.lokasi}
                                    Deskripsi: ${laporan.deskripsi}
                                """.trimIndent()

                                textSize = 16f
                            }

                            kartu.addView(isi)

                            val jarak = View(this@ListActivity).apply {
                                setPadding(0, 16, 0, 16)
                            }

                            container.addView(kartu)
                            container.addView(jarak)
                        }
                    }
                }
            }
        }
    }
}
