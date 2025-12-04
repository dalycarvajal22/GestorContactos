package com.dalyanacarvajal.moneytracker.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.dalyanacarvajal.moneytracker.R;
import com.dalyanacarvajal.moneytracker.data.models.Transaction;
import com.dalyanacarvajal.moneytracker.ui.viewmodels.TransactionViewModel;
import java.text.NumberFormat;
import java.util.Locale;

public class DashboardFragment extends Fragment {

    private TransactionViewModel viewModel;
    private TextView textBalance, textTotalIncome, textTotalExpenses;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(TransactionViewModel.class);

        initViews(view);
        setupObservers();
    }

    private void initViews(View view) {
        textBalance = view.findViewById(R.id.text_balance);
        textTotalIncome = view.findViewById(R.id.text_total_income);
        textTotalExpenses = view.findViewById(R.id.text_total_expenses);
    }

    private void setupObservers() {
        viewModel.getAllTransactions().observe(getViewLifecycleOwner(), transactions -> {
            double totalIncome = 0;
            double totalExpenses = 0;

            if (transactions != null) {
                for (Transaction transaction : transactions) {
                    // VERIFICACIÓN EXPLÍCITA
                    String tipo = String.valueOf(transaction.getType());
                    double monto = transaction.getAmount();

                    if (tipo.contains("CREDIT") || tipo.equals("CREDIT")) {
                        totalIncome += monto;
                    } else if (tipo.contains("DEBIT") || tipo.equals("DEBIT")) {
                        totalExpenses += monto;
                    }
                }
            }

            // Mostrar resultados
            NumberFormat format = NumberFormat.getCurrencyInstance(Locale.US);

            textTotalIncome.setText(format.format(totalIncome));
            textTotalExpenses.setText(format.format(totalExpenses));

            double balance = totalIncome - totalExpenses;
            textBalance.setText(format.format(balance));

            // Color
            textBalance.setTextColor(balance >= 0 ?
                    getResources().getColor(android.R.color.holo_green_dark) :
                    getResources().getColor(android.R.color.holo_red_dark));
        });
    }


}