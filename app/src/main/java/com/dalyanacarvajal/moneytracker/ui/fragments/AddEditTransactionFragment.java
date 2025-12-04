package com.dalyanacarvajal.moneytracker.ui.fragments;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.dalyanacarvajal.moneytracker.R;
import com.dalyanacarvajal.moneytracker.data.models.Transaction;
import com.dalyanacarvajal.moneytracker.ui.viewmodels.TransactionViewModel;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class AddEditTransactionFragment extends Fragment {

    private TransactionViewModel viewModel;
    private EditText editAmount, editDescription;
    private Spinner spinnerType, spinnerCategory, spinnerPaymentMethod;
    private Button buttonSelectDate, buttonSave;

    private Calendar selectedDate = Calendar.getInstance();
    private long transactionId = 0; // 0 = nuevo, >0 = editar

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_edit, container, false);


        if (getArguments() != null) {
            transactionId = getArguments().getLong("transaction_id", 0);
        }

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(TransactionViewModel.class);

        initViews(view);
        setupSpinners();
        setupDatePicker();
        setupSaveButton();

        if (transactionId > 0) {
            loadTransactionData();
        }
    }

    private void initViews(View view) {
        editAmount = view.findViewById(R.id.edit_amount);
        editDescription = view.findViewById(R.id.edit_description);
        spinnerType = view.findViewById(R.id.spinner_type);
        spinnerCategory = view.findViewById(R.id.spinner_category);
        spinnerPaymentMethod = view.findViewById(R.id.spinner_payment_method);
        buttonSelectDate = view.findViewById(R.id.button_select_date);
        buttonSave = view.findViewById(R.id.button_save);

        updateDateButtonText();
    }

    private void setupSpinners() {
        // Tipo de transacción
        ArrayAdapter<CharSequence> typeAdapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.transaction_types,
                android.R.layout.simple_spinner_item
        );
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(typeAdapter);

        // Categorias
        ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.categories,
                android.R.layout.simple_spinner_item
        );
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        // formas de pago
        ArrayAdapter<CharSequence> paymentAdapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.payment_methods,
                android.R.layout.simple_spinner_item
        );
        paymentAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPaymentMethod.setAdapter(paymentAdapter);
    }

    private void setupDatePicker() {
        buttonSelectDate.setOnClickListener(v -> showDatePickerDialog());
    }

    private void showDatePickerDialog() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                requireContext(),
                (view, year, month, dayOfMonth) -> {
                    selectedDate.set(year, month, dayOfMonth);
                    updateDateButtonText();
                },
                selectedDate.get(Calendar.YEAR),
                selectedDate.get(Calendar.MONTH),
                selectedDate.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    private void updateDateButtonText() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        buttonSelectDate.setText(dateFormat.format(selectedDate.getTime()));
    }

    private void setupSaveButton() {
        buttonSave.setOnClickListener(v -> saveTransaction());
    }

    private void loadTransactionData() {
        Transaction transaction = viewModel.getTransactionById(transactionId);
        if (transaction != null) {

            editAmount.setText(String.valueOf(transaction.getAmount()));
            editDescription.setText(transaction.getDescription());


            spinnerType.setSelection(transaction.getType() ==
                    Transaction.TransactionType.CREDIT ? 0 : 1);


            selectedDate.setTime(transaction.getDate());
            updateDateButtonText();
        }
    }

    private void saveTransaction() {
        // Validar datos
        String amountStr = editAmount.getText().toString();
        if (amountStr.isEmpty()) {
            editAmount.setError("Ingrese un monto");
            return;
        }

        double amount = Double.parseDouble(amountStr);
        Transaction.TransactionType type;
        if (spinnerType.getSelectedItem().toString().equals("INGRESO")) {
            type = Transaction.TransactionType.CREDIT;
        } else {
            type = Transaction.TransactionType.DEBIT;
        }

        String category = spinnerCategory.getSelectedItem().toString();
        String description = editDescription.getText().toString();
        String paymentMethod = spinnerPaymentMethod.getSelectedItem().toString();

        Transaction transaction = new Transaction(
                transactionId,
                type,
                amount,
                category,
                description,
                selectedDate.getTime(),
                paymentMethod
        );

        if (transactionId > 0) {
            viewModel.updateTransaction(transaction);
        } else {
            viewModel.insertTransaction(transaction);
        }

        requireActivity().onBackPressed();
    }
}
