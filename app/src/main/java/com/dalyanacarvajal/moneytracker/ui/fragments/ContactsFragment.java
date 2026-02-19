package com.dalyanacarvajal.moneytracker.ui.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dalyanacarvajal.moneytracker.R;
import com.dalyanacarvajal.moneytracker.data.models.Contact;
import com.dalyanacarvajal.moneytracker.databinding.FragmentContactsBinding;
import com.dalyanacarvajal.moneytracker.ui.adapters.ContactAdapter;
import com.dalyanacarvajal.moneytracker.ui.viewmodels.ContactViewModel;
import java.util.ArrayList;

public class ContactsFragment extends Fragment {

    private FragmentContactsBinding binding;
    private ContactViewModel viewModel;
    private ContactAdapter adapter;
    private SearchView searchView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentContactsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(ContactViewModel.class);

        setupRecyclerView();
        setupSearchView();
        setupObservers();
        setupListeners();
    }

    private void setupRecyclerView() {
        adapter = new ContactAdapter(
                contact -> {
                    // Editar contacto
                    AddEditContactFragment fragment = new AddEditContactFragment();
                    Bundle args = new Bundle();
                    args.putInt("contact_id", contact.getId());
                    fragment.setArguments(args);
                    requireActivity().getSupportFragmentManager()
                            .beginTransaction()
                            .replace(R.id.fragment_container, fragment)
                            .addToBackStack(null)
                            .commit();
                },
                contact -> {
                    // Eliminar contacto
                    showDeleteDialog(contact);
                }
        );

        binding.recyclerViewContacts.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerViewContacts.setAdapter(adapter);
    }

    private void setupSearchView() {
        binding.searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if (newText.isEmpty()) {
                    viewModel.getAllContacts().observe(getViewLifecycleOwner(),
                            contacts -> adapter.updateData(contacts));
                } else {
                    viewModel.searchContacts(newText).observe(getViewLifecycleOwner(),
                            contacts -> adapter.updateData(contacts));
                }
                return true;
            }
        });
    }

    private void setupObservers() {
        viewModel.getAllContacts().observe(getViewLifecycleOwner(), contacts -> {
            adapter.updateData(contacts);

            if (contacts == null || contacts.isEmpty()) {
                binding.textEmptyState.setVisibility(View.VISIBLE);
                binding.recyclerViewContacts.setVisibility(View.GONE);
            } else {
                binding.textEmptyState.setVisibility(View.GONE);
                binding.recyclerViewContacts.setVisibility(View.VISIBLE);
            }
        });
    }

    private void setupListeners() {
        binding.fabAddContact.setOnClickListener(v -> {
            AddEditContactFragment fragment = new AddEditContactFragment();
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        });
    }

    private void showDeleteDialog(Contact contact) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Eliminar Contacto")
                .setMessage("¿Estás seguro de eliminar a " + contact.getFullName() + "?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    viewModel.deleteContact(contact);
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}