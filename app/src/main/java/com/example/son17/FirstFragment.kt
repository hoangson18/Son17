package com.example.son17

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.son17.databinding.FragmentFirstBinding

class FirstFragment : Fragment(R.layout.fragment_first) {
    private lateinit var binding: FragmentFirstBinding

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding = FragmentFirstBinding.bind(view)

        binding.btnGiai.setOnClickListener {
            val a = binding.edtA.text.toString().toDoubleOrNull()
            val b = binding.edtB.text.toString().toDoubleOrNull()

            if (a == null || b == null) {
                binding.tvKetQua.text = "Vui lòng nhập số hợp lệ"
                return@setOnClickListener
            }

            if (a == 0.0) {
                if (b == 0.0) binding.tvKetQua.text = "Phương trình vô số nghiệm"
                else binding.tvKetQua.text = "Phương trình vô nghiệm"
            } else {
                val x = -b / a
                binding.tvKetQua.text = "Nghiệm x = $x"
            }
        }
    }
}