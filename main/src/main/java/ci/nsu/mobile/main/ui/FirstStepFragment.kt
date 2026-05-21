package ci.nsu.mobile.main.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController

import ci.nsu.mobile.main.databinding.FragmentFirstStepBinding
import ci.nsu.mobile.main.viewmodel.FirstStepVIewModel

class FirstStepFragment: Fragment() {
    private var _binding: FragmentFirstStepBinding? = null
    private  val binding get() = _binding!!
    private lateinit var viewModel: FirstStepVIewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstStepBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(this)[FirstStepVIewModel::class.java]
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.etInial.setText(viewModel.initialAmount.value)
        binding.etMonths.setText(viewModel.periodMonths.value)

        binding.etInial.setOnClickListener{
            viewModel.updateInialAmount(binding.etInial.text.toString())
        }
        binding.etMonths.setOnClickListener{
            viewModel.updatePeriodMonths(binding.etMonths.text.toString())
        }
        binding.btnNext.setOnClickListener{
            if(viewModel.isValid()){
                val data = viewModel.getData()!!
                val action = FirstStepFragmentDirections.actionFirstToSecond(
                    data.first, data.second
                )
                view.findNavController().navigate(action)
            }
        }

        binding.btnBack.setOnClickListener {
            view.findNavController().navigateUp()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}