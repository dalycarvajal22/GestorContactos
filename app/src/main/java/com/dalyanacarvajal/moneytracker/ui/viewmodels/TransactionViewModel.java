package com.dalyanacarvajal.moneytracker.ui.viewmodels;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.dalyanacarvajal.moneytracker.data.TransactionRepository;
import com.dalyanacarvajal.moneytracker.data.models.Transaction;
import java.util.List;

public class TransactionViewModel extends AndroidViewModel {

    private final TransactionRepository repository;

    public TransactionViewModel(Application application) {
        super(application);
        repository = new TransactionRepository(application);
    }

    public LiveData<List<Transaction>> getAllTransactions() {
        return repository.getAllTransactions();
    }

    public LiveData<List<Transaction>> getTransactionsByType(Transaction.TransactionType type) {
        return repository.getTransactionsByType(type);
    }

    public void insertTransaction(Transaction transaction) {
        repository.insertTransaction(transaction);
    }

    public void updateTransaction(Transaction transaction) {
        repository.updateTransaction(transaction);
    }

    public void deleteTransaction(Transaction transaction) {
        repository.deleteTransaction(transaction);
    }

    public Transaction getTransactionById(long id) {
        return repository.getTransactionById(id);
    }

    public LiveData<Double> getTotalIncome() {
        return repository.getTotalIncome();
    }

    public LiveData<Double> getTotalExpenses() {
        return repository.getTotalExpenses();
    }
}
