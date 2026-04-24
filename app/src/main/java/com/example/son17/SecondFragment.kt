package com.example.son17

    import android.os.Bundle
    import android.view.View
    import android.widget.ArrayAdapter
    import androidx.fragment.app.Fragment
    import com.example.son17.databinding.FragmentSecondBinding

    class SecondFragment : Fragment(R.layout.fragment_second) {
        private lateinit var binding: FragmentSecondBinding


        private val danhSachSo = mutableListOf<So>()
        private lateinit var adapter: ArrayAdapter<String>

        override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
            super.onViewCreated(view, savedInstanceState)
            binding = FragmentSecondBinding.bind(view)


            adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, mutableListOf())
            binding.lvDanhSach.adapter = adapter


            binding.btnThem.setOnClickListener {
                val value = binding.edtSo.text.toString().toDoubleOrNull()
                if (value != null) {
                    val newSo = So(danhSachSo.size + 1, value)
                    danhSachSo.add(newSo)
                    capNhatGiaoDien()
                    binding.edtSo.text.clear()
                }
            }


            binding.btnXoa.setOnClickListener {
                if (danhSachSo.isNotEmpty()) {
                    danhSachSo.removeAt(danhSachSo.size - 1)
                    capNhatGiaoDien()
                }
            }

            binding.btnSua.setOnClickListener {
                val value = binding.edtSo.text.toString().toDoubleOrNull()
                if (value != null && danhSachSo.isNotEmpty()) {
                    danhSachSo.last().giaTri = value
                    capNhatGiaoDien()
                }
            }
        }


        private fun capNhatGiaoDien() {
            val strings = danhSachSo.map { "ID: ${it.id} - Giá trị: ${it.giaTri}" }
            adapter.clear()
            adapter.addAll(strings)
            adapter.notifyDataSetChanged()
        }
    }