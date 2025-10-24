package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {
    private Context context;
    private List<Booking> bookingList;
    private Database database;

    public BookingAdapter(Context context, List<Booking> bookingList) {
        this.context = context;
        this.bookingList = bookingList;
        this.database = new Database(context);
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.booking_item, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking booking = bookingList.get(position);

        holder.roomName.setText(booking.getRoomName());
        holder.checkInDate.setText("Check-in: " + booking.getCheckInDate());
        holder.checkOutDate.setText("Check-out: " + booking.getCheckOutDate());
        holder.totalPrice.setText("Total: $" + booking.getTotalPrice());
        holder.status.setText("Status: " + booking.getStatus());

        if (booking.getStatus().equals("Cancelled")) {
            holder.cancelButton.setEnabled(false);
            holder.cancelButton.setText("Cancelled");
        } else {
            holder.cancelButton.setOnClickListener(v -> {
                database.cancelBooking(booking.getId());
                bookingList.get(position).setStatus("Cancelled");
                notifyDataSetChanged();
                Toast.makeText(context, "Booking Cancelled", Toast.LENGTH_SHORT).show();
            });
        }
    }

    @Override
    public int getItemCount() { return bookingList.size(); }

    public static class BookingViewHolder extends RecyclerView.ViewHolder {
        TextView roomName, checkInDate, checkOutDate, totalPrice, status;
        Button cancelButton;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            roomName = itemView.findViewById(R.id.textViewRoomName);
            checkInDate = itemView.findViewById(R.id.textViewDates);
            checkOutDate = itemView.findViewById(R.id.textViewDates);
            totalPrice = itemView.findViewById(R.id.textViewTotalPrice);
            status = itemView.findViewById(R.id.textViewStatus);
            cancelButton = itemView.findViewById(R.id.buttonCancelBooking);
        }
    }
}
