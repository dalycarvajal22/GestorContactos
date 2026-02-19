package com.dalyanacarvajal.moneytracker.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.dalyanacarvajal.moneytracker.R;
import com.dalyanacarvajal.moneytracker.data.models.Contact;
import java.util.ArrayList;
import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {

    private List<Contact> contacts = new ArrayList<>();
    private OnItemClickListener itemClickListener;
    private OnItemLongClickListener itemLongClickListener;

    public interface OnItemClickListener {
        void onItemClick(Contact contact);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Contact contact);
    }

    public ContactAdapter(OnItemClickListener clickListener,
                          OnItemLongClickListener longClickListener) {
        this.itemClickListener = clickListener;
        this.itemLongClickListener = longClickListener;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contacts.get(position);
        holder.bind(contact);

        holder.itemView.setOnClickListener(v -> {
            if (itemClickListener != null) {
                itemClickListener.onItemClick(contact);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (itemLongClickListener != null) {
                itemLongClickListener.onItemLongClick(contact);
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return contacts.size();
    }

    public void updateData(List<Contact> newContacts) {
        this.contacts = newContacts != null ? newContacts : new ArrayList<>();
        notifyDataSetChanged();
    }

    class ContactViewHolder extends RecyclerView.ViewHolder {

        TextView textFullName, textPhone, textEmail, textCompany;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            textFullName = itemView.findViewById(R.id.text_full_name);
            textPhone = itemView.findViewById(R.id.text_phone);
            textEmail = itemView.findViewById(R.id.text_email);
            textCompany = itemView.findViewById(R.id.text_company);
        }

        public void bind(Contact contact) {
            textFullName.setText(contact.getFullName());
            textPhone.setText(contact.getPhoneNumber());

            if (contact.getEmail() != null && !contact.getEmail().isEmpty()) {
                textEmail.setText(contact.getEmail());
                textEmail.setVisibility(View.VISIBLE);
            } else {
                textEmail.setVisibility(View.GONE);
            }

            if (contact.getCompany() != null && !contact.getCompany().isEmpty()) {
                textCompany.setText(contact.getCompany());
                textCompany.setVisibility(View.VISIBLE);
            } else {
                textCompany.setVisibility(View.GONE);
            }
        }
    }
}
