package com.dalyanacarvajal.moneytracker.ui.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dalyanacarvajal.moneytracker.R;
import com.dalyanacarvajal.moneytracker.data.models.Transaction;
import com.dalyanacarvajal.moneytracker.databinding.FragmentTransactionsBinding;
import com.dalyanacarvajal.moneytracker.ui.adapters.TransactionAdapter;
import com.dalyanacarvajal.moneytracker.ui.viewmodels.TransactionViewModel;
import java.util.ArrayList;
import java.util.List;

public class TransactionsFragment extends Fragment {

    private FragmentTransactionsBinding binding;
    private TransactionViewModel viewModel;
    private TransactionAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentTransactionsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(TransactionViewModel.class);

        setupRecyclerView();
        setupObservers();
        setupListeners();
    }

    private void setupRecyclerView() {
        adapter = new TransactionAdapter(
                new ArrayList<>(),
                transaction -> {
                    // Editar transacción
                    editTransaction(transaction);
                },
                transaction -> {
                    // Eliminar transacción
                    showDeleteDialog(transaction);
                }
        );

        binding.recyclerViewTransactions.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewTransactions.setAdapter(adapter);
    }

    private void setupObservers() {
        viewModel.getAllTransactions().observe(getViewLifecycleOwner(), transactions -> {
            if (transactions != null) {
                adapter.updateData(transactions);

                if (transactions.isEmpty()) {
                    binding.textEmptyState.setVisibility(View.VISIBLE);
                    binding.recyclerViewTransactions.setVisibility(View.GONE);
                } else {
                    binding.textEmptyState.setVisibility(View.GONE);
                    binding.recyclerViewTransactions.setVisibility(View.VISIBLE);
                }
            }
        });
    }

    private void setupListeners() {
        binding.fabAddTransaction.setOnClickListener(v -> {
            // Navegar a pantalla de transaccion
            addNewTransaction();
        });
    }

    private void editTransaction(Transaction transaction) {

        showMessage("Editar transacción: " + transaction.getDescription());
    }

    private void addNewTransaction() {

        showMessage("Agregar nueva transacción");
    }

    private void showDeleteDialog(Transaction transaction) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Eliminar Transacción")
                .setMessage("¿Estás seguro de eliminar esta transacción?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    viewModel.deleteTransaction(transaction);
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void showMessage(String message) {

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
