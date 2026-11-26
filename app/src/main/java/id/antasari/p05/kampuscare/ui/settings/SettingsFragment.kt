
package id.antasari.p05.kampuscare.ui.settings

import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import id.antasari.p05.kampuscare.R
import id.antasari.p05.kampuscare.databinding.FragmentSettingsBinding
import id.antasari.p05.kampuscare.viewmodel.LaporanViewModel
import id.antasari.p05.kampuscare.viewmodel.LaporanViewModelFactory

class SettingsFragment : Fragment(R.layout.fragment_settings) {

    private var _binding: FragmentSettingsBinding? = null

    private val binding
        get() = _binding!!

    override fun onViewCreated(
        view: View,
        savedInstanceState: android.os.Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentSettingsBinding.bind(view)

        val viewModel = ViewModelProvider(
            requireActivity(),
            LaporanViewModelFactory(requireContext())
        )[LaporanViewModel::class.java]

        binding.rbTerbaru.setOnClickListener {
            viewModel.setUrutan("TERBARU")
            binding.rbTerbaru.isChecked = true
            binding.rbTerlama.isChecked = false
        }

        binding.rbTerlama.setOnClickListener {
            viewModel.setUrutan("TERLAMA")
            binding.rbTerlama.isChecked = true
            binding.rbTerbaru.isChecked = false
        }

        binding.tvIdentitas.text =
            "KampusCare\n" +
                    "Aplikasi pencatatan fasilitas kampus\n" +
                    "Pengembang: Isi nama kamu"

        val mode = viewModel.urutan.value

        binding.rbTerbaru.isChecked =
            mode == "TERBARU"

        binding.rbTerlama.isChecked =
            mode == "TERLAMA"
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
