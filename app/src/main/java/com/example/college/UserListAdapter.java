package com.example.college;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.college.database.DatabaseHelper;
import java.util.List;

public class UserListAdapter extends RecyclerView.Adapter<UserListAdapter.ViewHolder> {

    private List<String> userList;
    private LayoutInflater layoutInflater;
    private OnItemClickListener itemClickListener;
    private DatabaseHelper databaseHelper;

    public interface OnItemClickListener {
        void onItemClick(int position, String username);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.itemClickListener = listener;
    }

    public UserListAdapter(Context context, List<String> userList) {
        this.layoutInflater = LayoutInflater.from(context);
        this.userList = userList;
        this.databaseHelper = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = layoutInflater.inflate(R.layout.list_item_user, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String username = userList.get(position);
        holder.usernameTextView.setText(username);

        // Set the position as tag for each button
        holder.viewButton.setTag(position);
        holder.editButton.setTag(position);
        holder.deleteButton.setTag(position);
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView usernameTextView;
        TextView viewButton;
        TextView editButton;
        TextView deleteButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            usernameTextView = itemView.findViewById(android.R.id.text1);
            viewButton = itemView.findViewById(R.id.view_btn);
            editButton = itemView.findViewById(R.id.edit_btn);
            deleteButton = itemView.findViewById(R.id.delete_btn);

            // Set click listener for the delete button
            deleteButton.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    String username = userList.get(position);
                    // Call method to delete user from database
                    if (databaseHelper.deleteUser(username)) {
                        // If deletion is successful, update the UI
                        userList.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, userList.size());
                    } else {
                        // Handle failure to delete user
                        // You can show a toast or perform any other appropriate action
                    }
                }
            });

            // Set click listeners for the view and edit buttons
            viewButton.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && itemClickListener != null) {
                    String username = userList.get(position);
                    itemClickListener.onItemClick(position, username);
                }
            });

            editButton.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    String username = userList.get(position);
                    // Start the Register activity to allow editing of user details
                    Intent intent = new Intent(itemView.getContext(), Register.class);
                    intent.putExtra("username", username); // Pass the username to the Register activity
                    itemView.getContext().startActivity(intent);
                }
            });
        }
    }
}
