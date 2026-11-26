
package id.antasari.p05.kampuscare.ui.home

import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import id.antasari.p05.kampuscare.MainActivity
import id.antasari.p05.kampuscare.R
import id.antasari.p05.kampuscare.databinding.FragmentHomeBinding
import id.antasari.p05.kampuscare.viewmodel.LaporanViewModel
import id.antasari.p05.kampuscare.viewmodel.LaporanViewModelFactory
import kotlinx.coroutines.launch

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null

    private val binding
        get() = _binding!!

    override fun onViewCreated(
        view: View,
        savedInstanceState: android.os.Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentHomeBinding.bind(view)

        val viewModel = ViewModelProvider(
            requireActivity(),
            LaporanViewModelFactory(requireContext())
        )[LaporanViewModel::class.java]

        binding.btnTambah.setOnClickListener {
            (requireActivity() as MainActivity).bukaForm()
        }

        binding.btnLihat.setOnClickListener {
            (requireActivity() as MainActivity).navigateToList()
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.jumlah.collect { jumlah ->
                binding.tvJumlah.text =
                    "Jumlah laporan: $jumlah"
            }
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
