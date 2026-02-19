package com.dalyanacarvajal.moneytracker.ui.viewmodels;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.dalyanacarvajal.moneytracker.data.ContactRepository;
import com.dalyanacarvajal.moneytracker.data.models.Contact;
import java.util.List;

public class ContactViewModel extends AndroidViewModel {

    private final ContactRepository repository;
    private LiveData<List<Contact>> allContacts;

    public ContactViewModel(@NonNull Application application) {
        super(application);
        repository = new ContactRepository(application);
        allContacts = repository.getAllContacts();
    }

    public LiveData<List<Contact>> getAllContacts() {
        return allContacts;
    }

    public LiveData<List<Contact>> searchContacts(String search) {
        return repository.searchContacts(search);
    }

    public void insertContact(Contact contact) {
        repository.insertContact(contact);
    }

    public void updateContact(Contact contact) {
        repository.updateContact(contact);
    }

    public void deleteContact(Contact contact) {
        repository.deleteContact(contact);
    }

    public Contact getContactById(int id) {
        return repository.getContactById(id);
    }
}
