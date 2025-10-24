package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    private Context context;
    private List<Room> roomList;

    public RoomAdapter(Context context, List<Room> roomList) {
        this.context = context;
        this.roomList = roomList;
    }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_room, parent, false);
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        Room room = roomList.get(position);
        holder.tvRoomName.setText(room.getName());
        holder.tvRoomPrice.setText("$" + room.getPrice() + " per night");
        holder.ivRoomImage.setImageResource(room.getImageResource());

        // Set click listener for "View Details" button
        holder.btnViewDetails.setOnClickListener(v -> {
            Intent intent = new Intent(context, RoomDetailsActivity.class);
            intent.putExtra("imageResource", room.getImageResource()); // FIX: Pass integer, not string
            intent.putExtra("roomName", room.getName());
            intent.putExtra("roomType", room.getType());
            intent.putExtra("roomPrice", room.getPrice()); // FIX: Pass integer directly
            intent.putExtra("description", room.getDescription());
            intent.putExtra("amenities", room.getAmenities());
            context.startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return roomList.size();
    }

    static class RoomViewHolder extends RecyclerView.ViewHolder {
        TextView tvRoomName, tvRoomPrice;
        ImageView ivRoomImage;
        Button btnViewDetails;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRoomName = itemView.findViewById(R.id.tv_room_name);
            tvRoomPrice = itemView.findViewById(R.id.tv_room_price);
            ivRoomImage = itemView.findViewById(R.id.iv_room_image);
            btnViewDetails = itemView.findViewById(R.id.btn_view_details);
        }
    }
}
