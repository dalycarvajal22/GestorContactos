package com.dalyanacarvajal.moneytracker.ui.viewmodels;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.dalyanacarvajal.moneytracker.data.UserRepository;
import com.dalyanacarvajal.moneytracker.data.models.User;

public class UserViewModel extends AndroidViewModel {

    private final UserRepository repository;

    public UserViewModel(@NonNull Application application) {
        super(application);
        repository = new UserRepository(application);
    }

    public void register(String username, String password) {
        User user = new User(0, username, password);
        repository.register(user);
    }

    public void login(String username, String password,
                      UserRepository.LoginCallback callback) {
        repository.login(username, password, callback);
    }
}