package com.dalyanacarvajal.moneytracker.data.database;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import android.content.Context;
import com.dalyanacarvajal.moneytracker.data.database.daos.UserDao;
import com.dalyanacarvajal.moneytracker.data.database.daos.ContactDao;
import com.dalyanacarvajal.moneytracker.data.models.User;
import com.dalyanacarvajal.moneytracker.data.models.Contact;

@Database(
        entities = {User.class, Contact.class},
        version = 2,
        exportSchema = false
)
public abstract class MoneyTrackerDatabase extends RoomDatabase {

    public abstract UserDao userDao();
    public abstract ContactDao contactDao();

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
