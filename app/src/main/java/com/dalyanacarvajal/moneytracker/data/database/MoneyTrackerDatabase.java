package com.dalyanacarvajal.moneytracker.data.database;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import android.content.Context;
import com.dalyanacarvajal.moneytracker.data.database.daos.CategoryDao;
import com.dalyanacarvajal.moneytracker.data.database.daos.TransactionDao;
import com.dalyanacarvajal.moneytracker.data.models.Category;
import com.dalyanacarvajal.moneytracker.data.models.Transaction;

@Database(
        entities = {Transaction.class, Category.class}, // ← TABLAS INCLUIDAS
        version = 1,
        exportSchema = false
)
@TypeConverters(Converters.class)
public abstract class MoneyTrackerDatabase extends RoomDatabase {

    public abstract TransactionDao transactionDao();
    public abstract CategoryDao categoryDao();

    private static volatile MoneyTrackerDatabase INSTANCE;

    public static MoneyTrackerDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (MoneyTrackerDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    MoneyTrackerDatabase.class,
                                    "money_tracker_db"
                            ).fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
