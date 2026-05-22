package ci.nsu.mobile.main.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import ci.nsu.mobile.main.R
import ci.nsu.mobile.main.data.database.DepositEntity
import ci.nsu.mobile.main.data.repository.DepositRepository
import ci.nsu.mobile.main.databinding.FragmentResultBinding
import ci.nsu.mobile.main.viewmodel.ResultVIewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ResultFragment : Fragment() {
    private var _binding: FragmentResultBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ResultVIewModel
    private lateinit var repository: DepositRepository

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResultBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(this)[ResultViewModel::class.java]
        repository = DepositRepository(requireContext())
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = arguments?.let {
            ResultFragmentArgs.fromBundle(it)
        }

        if (args != null) {
            viewModel.initialAmount = args.initialAmount
            viewModel.periodMonths = args.periodMonths
            viewModel.interestRate = args.interestRate
            viewModel.monthlyTopUp = args.monthlyTopUp
            viewModel.calculate()

            val result = """
                Стартовый взнос: ${viewModel.initialAmount} ₽
                Срок вклада: ${viewModel.periodMonths} месяцев
                Процентная ставка: ${viewModel.interestRate}%
                ${if (viewModel.monthlyTopUp != null) "Ежемесячное пополнение: ${viewModel.monthlyTopUp} ₽\n" else ""}
                
                Начисленные проценты: ${String.format("%.2f", viewModel.interestEarned)} ₽
                Итоговая сумма: ${String.format("%.2f", viewModel.finalAmount)} ₽
            """.trimIndent()

            binding.tvResult.text = result
        }

        binding.btnSave.setOnClickListener {
            val deposit = DepositEntity(
                initialAmount = viewModel.initialAmount,
                periodMonths = viewModel.periodMonths,
                interestRate = viewModel.interestRate,
                monthlyTopUp = viewModel.monthlyTopUp,
                finalAmount = viewModel.finalAmount,
                interestEarned = viewModel.interestEarned
            )

            CoroutineScope(Dispatchers.IO).launch {
                repository.saveDeposit(deposit)
            }

            view.findNavController().navigate(R.id.action_result_to_main)
        }

        binding.btnBack.setOnClickListener {
            view.findNavController().navigate(R.id.action_result_to_main)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}