package com.dalyanacarvajal.moneytracker.data.database.daos;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.dalyanacarvajal.moneytracker.data.models.Contact;
import java.util.List;

@Dao
public interface ContactDao {  // ← INTERFACE

    @Insert
    long insert(Contact contact);

    @Update
    void update(Contact contact);

    @Delete
    void delete(Contact contact);

    @Query("SELECT * FROM contacts ORDER BY fullName ASC")
    LiveData<List<Contact>> getAllContacts();

    @Query("SELECT * FROM contacts WHERE fullName LIKE '%' || :search || '%' ORDER BY fullName ASC")
    LiveData<List<Contact>> searchContacts(String search);

    @Query("SELECT * FROM contacts WHERE id = :id")
    Contact getContactById(int id);
}
