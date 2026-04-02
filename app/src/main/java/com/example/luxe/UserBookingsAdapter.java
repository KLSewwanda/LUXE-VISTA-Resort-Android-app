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

public class UserBookingsAdapter extends RecyclerView.Adapter<UserBookingsAdapter.ViewHolder> {
    private Context context;
    private List<UserBooking> bookingList;
    private OnBookingActionListener listener;

    public interface OnBookingActionListener {
        void onCancelBooking(UserBooking booking);
    }

    public UserBookingsAdapter(Context context, List<UserBooking> bookingList, OnBookingActionListener listener) {
        this.context = context;
        this.bookingList = bookingList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_user_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        UserBooking booking = bookingList.get(position);
        holder.tvRoomName.setText(booking.getRoomName());
        holder.tvBookingDetails.setText(
                "People: " + booking.getNumPeople() +
                        "\nStart: " + booking.getStartDate() +
                        "\nEnd: " + booking.getEndDate());

        holder.btnCancelBooking.setOnClickListener(v -> listener.onCancelBooking(booking));
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvRoomName, tvBookingDetails;
        Button btnCancelBooking;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRoomName = itemView.findViewById(R.id.tvRoomName);
            tvBookingDetails = itemView.findViewById(R.id.tvBookingDetails);
            btnCancelBooking = itemView.findViewById(R.id.btnCancelBooking);
        }
    }
}
