package ci.nsu.mobile.main.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import ci.nsu.mobile.main.R
import ci.nsu.mobile.main.databinding.FragemnetSecondStepBinding
import ci.nsu.mobile.main.viewmodel.SecondStepVIewModel

class SecondStepFragment : Fragment() {
    private var _binding: FragemnetSecondStepBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: SecondStepVIewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragemnetSecondStepBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(this)[SecondStepVIewModel::class.java]
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = arguments?.let {
            SecondStepFragmentAr.fromBundle(it)
        }

        if (args != null) {
            viewModel.periodMonths = args.periodMonths
            viewModel.calculateRate()
            binding.tvRate.text = "${viewModel.interestRate}%"

            if (viewModel.periodMonths <= 0) {
                binding.tvWarning.text = "Срок вклада не указан!"
            }
        }

        binding.btnCalc.setOnClickListener {
            viewModel.monthlyTopUp = binding.etTopup.text.toString()
            val topUp = viewModel.getMonthlyToUpValue()

            val action = SecondStepFragmentDirections.actionSecondToResult(
                initialAmount = args?.initialAmount ?: 0.0,
                periodMonths = viewModel.periodMonths,
                interestRate = viewModel.interestRate,
                monthlyTopUp = topUp
            )
            view.findNavController().navigate(action)
        }

        binding.btnBack.setOnClickListener {
            view.findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}