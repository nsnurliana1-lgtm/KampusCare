
package id.antasari.p05.kampuscare.ui.list

import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import id.antasari.p05.kampuscare.MainActivity
import id.antasari.p05.kampuscare.R
import id.antasari.p05.kampuscare.databinding.FragmentListBinding
import id.antasari.p05.kampuscare.viewmodel.LaporanViewModel
import id.antasari.p05.kampuscare.viewmodel.LaporanViewModelFactory
import kotlinx.coroutines.launch

class ListFragment : Fragment(R.layout.fragment_list) {

    private var _binding: FragmentListBinding? = null

    private val binding
        get() = _binding!!

    private var adapter: LaporanAdapter? = null

    override fun onViewCreated(
        view: View,
        savedInstanceState: android.os.Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentListBinding.bind(view)

        val viewModel = ViewModelProvider(
            requireActivity(),
            LaporanViewModelFactory(requireContext())
        )[LaporanViewModel::class.java]

        adapter = LaporanAdapter { laporan ->
            (requireActivity() as MainActivity)
                .bukaDetail(laporan.id)
        }

        binding.rvLaporan.layoutManager =
            LinearLayoutManager(requireContext())

        binding.rvLaporan.adapter = adapter

        binding.btnTambah.setOnClickListener {
            (requireActivity() as MainActivity).bukaForm()
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.daftar.collect { data ->

                adapter?.submitList(data)

                binding.tvKosong.visibility =
                    if (data.isEmpty()) View.VISIBLE
                    else View.GONE

                binding.rvLaporan.visibility =
                    if (data.isEmpty()) View.GONE
                    else View.VISIBLE
            }
        }
    }

    override fun onDestroyView() {
        binding.rvLaporan.adapter = null
        adapter = null
        _binding = null

        super.onDestroyView()
    }
}
