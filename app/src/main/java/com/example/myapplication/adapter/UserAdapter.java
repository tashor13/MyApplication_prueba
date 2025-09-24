package com.example.myapplication.adapter;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myapplication.R;
import com.example.myapplication.model.User;

import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private Context context;
    private List<User> userList;

    public UserAdapter(Context context, List<User> userList) {
        this.context = context;
        this.userList = userList;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = userList.get(position);

        // Cargar imagen con Glide
        Glide.with(context)
                .load(user.getPicture().getLarge()) // o .getMedium() o .getThumbnail()
                .placeholder(R.drawable.ic_launcher_background) // Imagen de placeholder
                .error(R.drawable.ic_launcher_background) // Imagen en caso de error
                .into(holder.imageViewUser);

        holder.textViewName.setText(String.format("%s %s", user.getName().getFirst(), user.getName().getLast()));
        holder.textViewCountry.setText(user.getLocation().getCountry());
        holder.textViewEmail.setText(user.getEmail());
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public static class UserViewHolder extends RecyclerView.ViewHolder {
        ImageView imageViewUser;
        TextView textViewName;
        TextView textViewCountry;
        TextView textViewEmail;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewUser = itemView.findViewById(R.id.imageViewUser);
            textViewName = itemView.findViewById(R.id.textViewName);
            textViewCountry = itemView.findViewById(R.id.textViewCountry);
            textViewEmail = itemView.findViewById(R.id.textViewEmail);
        }
    }
}
