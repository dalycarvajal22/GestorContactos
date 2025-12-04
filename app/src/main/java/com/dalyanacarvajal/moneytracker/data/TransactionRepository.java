package com.dalyanacarvajal.moneytracker.data;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.dalyanacarvajal.moneytracker.data.database.MoneyTrackerDatabase;
import com.dalyanacarvajal.moneytracker.data.database.daos.TransactionDao;
import com.dalyanacarvajal.moneytracker.data.models.Transaction;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TransactionRepository {

    private final TransactionDao transactionDao;
    private final ExecutorService executorService;

    public TransactionRepository(Application application) {
        MoneyTrackerDatabase database = MoneyTrackerDatabase.getDatabase(application);
        this.transactionDao = database.transactionDao();
        this.executorService = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<Transaction>> getAllTransactions() {
        return transactionDao.getAllTransactions();
    }

    public LiveData<List<Transaction>> getTransactionsByType(Transaction.TransactionType type) {
        return transactionDao.getTransactionsByType(type);
    }

    public void insertTransaction(Transaction transaction) {
        executorService.execute(() -> {
            transactionDao.insert(transaction);
        });
    }

    public void updateTransaction(Transaction transaction) {
        executorService.execute(() -> {
            transactionDao.update(transaction);
        });
    }

    public void deleteTransaction(Transaction transaction) {
        executorService.execute(() -> {
            transactionDao.delete(transaction);
        });
    }

    public Transaction getTransactionById(long id) {
        return transactionDao.getTransactionById(id);
    }

    public LiveData<Double> getTotalIncome() {
        return transactionDao.getTotalIncome();
    }

    public LiveData<Double> getTotalExpenses() {
        return transactionDao.getTotalExpenses();
    }
}
