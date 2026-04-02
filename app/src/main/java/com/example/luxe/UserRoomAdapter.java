package com.example.luxe;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class UserRoomAdapter extends RecyclerView.Adapter<UserRoomAdapter.RoomViewHolder> {

    private final Context context;
    private final List<UserRoom> roomList;
    private final OnRoomClickListener listener;

    public UserRoomAdapter(Context context, List<UserRoom> roomList, OnRoomClickListener listener) {
        this.context = context;
        this.roomList = roomList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_user_room, parent, false);
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        UserRoom room = roomList.get(position);
        holder.tvRoomName.setText(room.getName());
        holder.tvRoomDescription.setText(room.getDescription());
        holder.tvRoomPrice.setText("Price: $" + room.getPrice());

        holder.btnBookRoom.setOnClickListener(v -> listener.onRoomBooked(room));
    }

    @Override
    public int getItemCount() {
        return roomList.size();
    }

    public static class RoomViewHolder extends RecyclerView.ViewHolder {
        TextView tvRoomName, tvRoomDescription, tvRoomPrice;
        Button btnBookRoom;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRoomName = itemView.findViewById(R.id.tvRoomName);
            tvRoomDescription = itemView.findViewById(R.id.tvRoomDescription);
            tvRoomPrice = itemView.findViewById(R.id.tvRoomPrice);
            btnBookRoom = itemView.findViewById(R.id.btnBookRoom);
        }
    }

    public interface OnRoomClickListener {
        void onRoomBooked(UserRoom room);
    }
}
