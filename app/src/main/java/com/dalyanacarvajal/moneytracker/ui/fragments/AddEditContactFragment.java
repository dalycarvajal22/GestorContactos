package com.dalyanacarvajal.moneytracker.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.dalyanacarvajal.moneytracker.R;
import com.dalyanacarvajal.moneytracker.data.models.Contact;
import com.dalyanacarvajal.moneytracker.ui.viewmodels.ContactViewModel;

public class AddEditContactFragment extends Fragment {

    private ContactViewModel viewModel;
    private EditText editFullName, editPhone, editEmail, editCompany;
    private Button btnSave;
    private int contactId = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_edit_contact, container, false);

        if (getArguments() != null) {
            contactId = getArguments().getInt("contact_id", 0);
        }

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(ContactViewModel.class);

        initViews(view);
        setupSaveButton();

        if (contactId > 0) {
            loadContactData();
        }
    }

    private void initViews(View view) {
        editFullName = view.findViewById(R.id.edit_full_name);
        editPhone = view.findViewById(R.id.edit_phone);
        editEmail = view.findViewById(R.id.edit_email);
        editCompany = view.findViewById(R.id.edit_company);
        btnSave = view.findViewById(R.id.btn_save);
    }

    private void setupSaveButton() {
        btnSave.setOnClickListener(v -> saveContact());
    }

    private void loadContactData() {
        Contact contact = viewModel.getContactById(contactId);
        if (contact != null) {
            editFullName.setText(contact.getFullName());
            editPhone.setText(contact.getPhoneNumber());
            editEmail.setText(contact.getEmail());
            editCompany.setText(contact.getCompany());
        }
    }

    private void saveContact() {
        String fullName = editFullName.getText().toString().trim();
        String phone = editPhone.getText().toString().trim();
        String email = editEmail.getText().toString().trim();
        String company = editCompany.getText().toString().trim();

        if (fullName.isEmpty()) {
            editFullName.setError("Nombre es requerido");
            return;
        }

        if (phone.isEmpty()) {
            editPhone.setError("Teléfono es requerido");
            return;
        }

        Contact contact = new Contact(
                contactId,
                fullName,
                phone,
                email.isEmpty() ? null : email,
                company.isEmpty() ? null : company
        );

        if (contactId > 0) {
            viewModel.updateContact(contact);
            Toast.makeText(getContext(), "Contacto actualizado", Toast.LENGTH_SHORT).show();
        } else {
            viewModel.insertContact(contact);
            Toast.makeText(getContext(), "Contacto guardado", Toast.LENGTH_SHORT).show();
        }

        requireActivity().onBackPressed();
    }
}
