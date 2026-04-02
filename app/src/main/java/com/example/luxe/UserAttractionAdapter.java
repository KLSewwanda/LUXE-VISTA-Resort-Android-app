package com.example.luxe;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.bumptech.glide.Glide;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;

public class UserAttractionAdapter extends RecyclerView.Adapter<UserAttractionAdapter.ViewHolder> {

    private Context context;
    private List<UserAttraction> attractions;

    public UserAttractionAdapter(Context context, List<UserAttraction> attractions) {
        this.context = context;
        this.attractions = attractions;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_user_attraction, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        UserAttraction attraction = attractions.get(position);

        holder.tvName.setText(attraction.getName());
        holder.tvDescription.setText(attraction.getDescription());
        holder.tvLocation.setText(attraction.getLocation());

        if (attraction.getImagePath() != null && !attraction.getImagePath().isEmpty()) {
            Uri imageUri = Uri.parse(attraction.getImagePath());
            Glide.with(context)
                    .load(imageUri)
                    .placeholder(R.drawable.img) // Default image
                    .error(R.drawable.img)       // Error image
                    .into(holder.ivImage);
        } else {
            holder.ivImage.setImageResource(R.drawable.img); // Default image
        }
    }


    @Override
    public int getItemCount() {
        return attractions.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDescription, tvLocation;
        ImageView ivImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            ivImage = itemView.findViewById(R.id.ivImage);
        }
    }
}
