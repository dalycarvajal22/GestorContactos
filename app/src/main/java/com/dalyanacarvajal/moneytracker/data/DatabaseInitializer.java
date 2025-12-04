package com.dalyanacarvajal.moneytracker.data;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.dalyanacarvajal.moneytracker.data.database.MoneyTrackerDatabase;
import com.dalyanacarvajal.moneytracker.data.database.daos.TransactionDao;
import com.dalyanacarvajal.moneytracker.data.models.Transaction;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DatabaseInitializer {

    public static void populateDatabase(Application application) {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
            MoneyTrackerDatabase database = MoneyTrackerDatabase.getDatabase(application);
            TransactionDao dao = database.transactionDao();

            // Verifica si ya hay datos
            List<Transaction> existing = dao.getAllTransactions().getValue();
            if (existing == null || existing.isEmpty()) {

                Calendar cal = Calendar.getInstance();

                // Ingresos
                dao.insert(new Transaction(
                        0, Transaction.TransactionType.CREDIT, 1500.00,
                        "Salario", "Pago mensual",
                        cal.getTime(), "Transferencia"
                ));

                // Gastos
                cal.add(Calendar.DAY_OF_MONTH, -1);
                dao.insert(new Transaction(
                        0, Transaction.TransactionType.DEBIT, 45.50,
                        "Comida", "Almuerzo restaurante",
                        cal.getTime(), "Tarjeta de Crédito"
                ));

                cal.add(Calendar.DAY_OF_MONTH, -2);
                dao.insert(new Transaction(
                        0, Transaction.TransactionType.DEBIT, 25.00,
                        "Transporte", "Gasolina",
                        cal.getTime(), "Efectivo"
                ));
            }
        });
    }
}
