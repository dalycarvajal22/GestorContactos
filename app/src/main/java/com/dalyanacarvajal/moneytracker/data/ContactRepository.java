package com.dalyanacarvajal.moneytracker.data;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.dalyanacarvajal.moneytracker.data.database.MoneyTrackerDatabase;
import com.dalyanacarvajal.moneytracker.data.database.daos.ContactDao;
import com.dalyanacarvajal.moneytracker.data.models.Contact;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ContactRepository {

    private final ContactDao contactDao;
    private final ExecutorService executorService;

    public ContactRepository(Application application) {
        MoneyTrackerDatabase database = MoneyTrackerDatabase.getDatabase(application);
        this.contactDao = database.contactDao();
        this.executorService = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<Contact>> getAllContacts() {
        return contactDao.getAllContacts();
    }

    public LiveData<List<Contact>> searchContacts(String search) {
        return contactDao.searchContacts(search);
    }

    public void insertContact(Contact contact) {
        executorService.execute(() -> contactDao.insert(contact));
    }

    public void updateContact(Contact contact) {
        executorService.execute(() -> contactDao.update(contact));
    }

    public void deleteContact(Contact contact) {
        executorService.execute(() -> contactDao.delete(contact));
    }

    public Contact getContactById(int id) {
        return contactDao.getContactById(id);
    }
}
