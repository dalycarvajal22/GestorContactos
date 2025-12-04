package com.dalyanacarvajal.moneytracker.data.database.daos;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.dalyanacarvajal.moneytracker.data.models.Category;
import com.dalyanacarvajal.moneytracker.data.models.Transaction;
import java.util.List;

@Dao
public interface CategoryDao {

    @Insert
    void insert(Category category);

    @Update
    void update(Category category);

    @Delete
    void delete(Category category);

    @Query("SELECT * FROM categories")
    List<Category> getAllCategories();

    @Query("SELECT * FROM categories WHERE type = :type")
    List<Category> getCategoriesByType(Transaction.TransactionType type);
}
