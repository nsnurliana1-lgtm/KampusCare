
package id.antasari.p05.kampuscare.ui.detail

import android.app.AlertDialog
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import id.antasari.p05.kampuscare.MainActivity
import id.antasari.p05.kampuscare.R
import id.antasari.p05.kampuscare.databinding.FragmentDetailBinding
import id.antasari.p05.kampuscare.viewmodel.LaporanViewModel
import id.antasari.p05.kampuscare.viewmodel.LaporanViewModelFactory
import kotlinx.coroutines.launch

class DetailFragment : Fragment(R.layout.fragment_detail) {

    companion object {

        private const val ARG_ID = "arg_id"

        fun newInstance(id: Long): DetailFragment {

            return DetailFragment().apply {
                arguments = android.os.Bundle().apply {
                    putLong(ARG_ID, id)
                }
            }
        }
    }

    private var _binding: FragmentDetailBinding? = null

    private val binding
        get() = _binding!!

    override fun onViewCreated(
        view: View,
        savedInstanceState: android.os.Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentDetailBinding.bind(view)

        val viewModel = ViewModelProvider(
            requireActivity(),
            LaporanViewModelFactory(requireContext())
        )[LaporanViewModel::class.java]

        val id = requireArguments().getLong(ARG_ID)

        viewLifecycleOwner.lifecycleScope.launch {

            val laporan = viewModel.get(id)

            if (laporan == null) {

                binding.tvJudul.text =
                    "Laporan tidak ditemukan"

                binding.btnUbah.visibility = View.GONE
                binding.btnHapus.visibility = View.GONE

            } else {

                binding.tvJudul.text = laporan.judul

                binding.tvKategori.text =
                    "Kategori: ${laporan.kategori}"

                binding.tvLokasi.text =
                    "Lokasi: ${laporan.lokasi}"

                binding.tvDeskripsi.text =
                    laporan.deskripsi

                binding.tvWaktu.text =
                    "Tersimpan secara lokal"

                binding.btnUbah.setOnClickListener {

                    (requireActivity() as MainActivity)
                        .bukaForm(laporan.id)
                }

                binding.btnHapus.setOnClickListener {

                    AlertDialog.Builder(requireContext())
                        .setTitle("Hapus laporan?")
                        .setMessage(
                            "Apakah kamu yakin ingin menghapus laporan ini?"
                        )
                        .setNegativeButton("Batal", null)
                        .setPositiveButton("Hapus") { _, _ ->

                            viewLifecycleOwner.lifecycleScope.launch {

                                viewModel.hapus(id)

                                (requireActivity() as MainActivity)
                                    .tampilkanDaftarPublic()
                            }
                        }
                        .show()
                }
            }
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
