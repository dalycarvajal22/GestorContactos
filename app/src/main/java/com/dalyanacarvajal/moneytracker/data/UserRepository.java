package com.dalyanacarvajal.moneytracker.data;

import android.app.Application;
import com.dalyanacarvajal.moneytracker.data.database.MoneyTrackerDatabase;
import com.dalyanacarvajal.moneytracker.data.database.daos.UserDao;
import com.dalyanacarvajal.moneytracker.data.models.User;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UserRepository {

    private final UserDao userDao;
    private final ExecutorService executorService;

    public UserRepository(Application application) {
        MoneyTrackerDatabase database = MoneyTrackerDatabase.getDatabase(application);
        this.userDao = database.userDao();
        this.executorService = Executors.newSingleThreadExecutor();
    }

    public void register(User user) {
        executorService.execute(() -> userDao.insert(user));
    }

    public void login(String username, String password, LoginCallback callback) {
        executorService.execute(() -> {
            User user = userDao.login(username, password);
            callback.onResult(user != null);
        });
    }

    public interface LoginCallback {
        void onResult(boolean success);
    }
}
