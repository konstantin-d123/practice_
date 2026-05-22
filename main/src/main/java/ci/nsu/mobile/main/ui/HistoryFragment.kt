package ci.nsu.mobile.main.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ci.nsu.mobile.main.R
import ci.nsu.mobile.main.data.database.DepositEntity
import ci.nsu.mobile.main.data.repository.DepositRepository
import ci.nsu.mobile.main.databinding.FragmentHistoryBinding
import ci.nsu.mobile.main.databinding.ItemHistoryBinding
import ci.nsu.mobile.main.viewmodel.HistoryVIewModel

class HistoryFragment : Fragment() {
    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: HistoryVIewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        val repository = DepositRepository(requireContext())
        viewModel = ViewModelProvider(this) {
            HistoryViewModelFactory(repository)
        }.get(HistoryViewModel::class.java)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = HistoryAdapter { deposit ->
            showDetails(deposit)
        }

        binding.rvHistory.layoutManager = LinearLayoutManager(context)
        binding.rvHistory.adapter = adapter

        viewModel.deposits.observe(viewLifecycleOwner) { deposits ->
            adapter.submitList(deposits)
        }

        binding.btnBack.setOnClickListener {
            view.findNavController().navigateUp()
        }
    }

    private fun showDetails(deposit: DepositEntity) {
        val message = """
            Стартовый взнос: ${deposit.initialAmount} ₽
            Срок: ${deposit.periodMonths} мес.
            Ставка: ${deposit.interestRate}%
            ${if (deposit.monthlyTopUp != null) "Пополнение: ${deposit.monthlyTopUp} ₽/мес\n" else ""}
            Начислено процентов: ${String.format("%.2f", deposit.interestEarned)} ₽
            Итоговая сумма: ${String.format("%.2f", deposit.finalAmount)} ₽
            Дата: ${viewModel.formatDate(deposit.date)}
        """.trimIndent()

        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Детали расчёта")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

class HistoryAdapter(private val onClick: (DepositEntity) -> Unit) :
    RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    private var items = listOf<DepositEntity>()

    fun submitList(list: List<DepositEntity>) {
        items = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHistoryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position], onClick)
    }

    override fun getItemCount() = items.size

    class ViewHolder(private val binding: ItemHistoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(deposit: DepositEntity, onClick: (DepositEntity) -> Unit) {
            val date = java.text.SimpleDateFormat("dd.MM.yyyy HH:mm", java.util.Locale.getDefault())
                .format(java.util.Date(deposit.date))

            binding.tvDate.text = date
            binding.tvInitial.text = "Стартовый взнос: ${deposit.initialAmount} ₽"
            binding.tvFinal.text = "Итоговая сумма: ${String.format("%.2f", deposit.finalAmount)} ₽"

            binding.root.setOnClickListener { onClick(deposit) }
        }
    }
}

class HistoryViewModelFactory(private val repository: DepositRepository) :
    ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HistoryViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HistoryViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}