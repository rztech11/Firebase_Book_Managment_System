package com.example.firebasemobileapplication;

import android.app.AlertDialog;
import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.*;
import java.util.ArrayList;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> {

    Context context;
    ArrayList<Book> list;
    FirebaseFirestore db = FirebaseFirestore.getInstance();
    String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

    public BookAdapter(Context context, ArrayList<Book> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_book, parent, false);
        return new BookViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book b = list.get(position);
        holder.titleTv.setText(b.getTitle());
        holder.authorTv.setText("Author: " + b.getAuthor());
        holder.isbnTv.setText("ISBN: " + b.getIsbn());
        holder.yearTv.setText("Year: " + b.getYear());

        // delete
        holder.deleteBtn.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Delete Book")
                    .setMessage("Are you sure you want to delete this book?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        db.collection("books").document(uid)
                                .collection("userBooks")
                                .document(b.getId())
                                .delete()
                                .addOnSuccessListener(unused -> {
                                    Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show();
                                    list.remove(position);
                                    notifyItemRemoved(position);
                                });
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        // update title
        holder.updateBtn.setOnClickListener(v -> {
            db.collection("books").document(uid)
                    .collection("userBooks")
                    .document(b.getId())
                    .update("title", b.getTitle() + " (Updated)")
                    .addOnSuccessListener(unused ->
                            Toast.makeText(context, "Book updated", Toast.LENGTH_SHORT).show());
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class BookViewHolder extends RecyclerView.ViewHolder {
        TextView titleTv, authorTv, isbnTv, yearTv;
        Button updateBtn, deleteBtn;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTv = itemView.findViewById(R.id.titleTv);
            authorTv = itemView.findViewById(R.id.authorTv);
            isbnTv = itemView.findViewById(R.id.isbnTv);
            yearTv = itemView.findViewById(R.id.yearTv);
            updateBtn = itemView.findViewById(R.id.updateBtn);
            deleteBtn = itemView.findViewById(R.id.deleteBtn);
        }
    }
}
