package com.dalyanacarvajal.moneytracker.data.database.daos;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.dalyanacarvajal.moneytracker.data.models.User;

@Dao
public interface UserDao {  // ← INTERFACE

    @Insert
    void insert(User user);

    @Query("SELECT * FROM users WHERE username = :username AND password = :password")
    User login(String username, String password);

    @Query("SELECT * FROM users WHERE username = :username")
    User getUserByUsername(String username);
}
