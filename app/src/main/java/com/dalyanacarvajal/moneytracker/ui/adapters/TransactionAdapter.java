package com.dalyanacarvajal.moneytracker.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.dalyanacarvajal.moneytracker.R;
import com.dalyanacarvajal.moneytracker.data.models.Transaction;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder> {

    private List<Transaction> transactions;
    private OnItemClickListener itemClickListener;
    private OnItemLongClickListener itemLongClickListener;

    public interface OnItemClickListener {
        void onItemClick(Transaction transaction);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Transaction transaction);
    }

    public TransactionAdapter(List<Transaction> transactions,
                              OnItemClickListener clickListener,
                              OnItemLongClickListener longClickListener) {
        this.transactions = transactions;
        this.itemClickListener = clickListener;
        this.itemLongClickListener = longClickListener;
    }

    @NonNull
    @Override
    public TransactionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_transaction, parent, false);
        return new TransactionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransactionViewHolder holder, int position) {
        Transaction transaction = transactions.get(position);
        holder.bind(transaction);

        holder.itemView.setOnClickListener(v -> {
            if (itemClickListener != null) {
                itemClickListener.onItemClick(transaction);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (itemLongClickListener != null) {
                itemLongClickListener.onItemLongClick(transaction);
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return transactions.size();
    }

    public void updateData(List<Transaction> newTransactions) {
        this.transactions = newTransactions;
        notifyDataSetChanged();
    }

    class TransactionViewHolder extends RecyclerView.ViewHolder {

        TextView textCategory, textDescription, textAmount, textDate;

        public TransactionViewHolder(@NonNull View itemView) {
            super(itemView);
            textCategory = itemView.findViewById(R.id.text_category);
            textDescription = itemView.findViewById(R.id.text_description);
            textAmount = itemView.findViewById(R.id.text_amount);
            textDate = itemView.findViewById(R.id.text_date);
        }

        public void bind(Transaction transaction) {
            textCategory.setText(transaction.getCategory());
            textDescription.setText(transaction.getDescription() != null ?
                    transaction.getDescription() : "");

            if (transaction.getType() == Transaction.TransactionType.CREDIT) {
                textAmount.setText("+ $" + transaction.getAmount());
                textAmount.setTextColor(itemView.getContext()
                        .getResources().getColor(android.R.color.holo_green_dark));
            } else {
                textAmount.setText("- $" + transaction.getAmount());
                textAmount.setTextColor(itemView.getContext()
                        .getResources().getColor(android.R.color.holo_red_dark));
            }

            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            textDate.setText(dateFormat.format(transaction.getDate()));
        }
    }
}
