package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RoomAdapter1 extends RecyclerView.Adapter<RoomAdapter1.RoomViewHolder> {

    private Context context;
    private List<RoomModel> roomList;

    public RoomAdapter1(Context context, List<RoomModel> roomList) {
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
        RoomModel room = roomList.get(position);
        holder.tvRoomName.setText(room.getRoomName());
        holder.tvRoomType.setText("Type: " + room.getRoomType());
        holder.tvRoomPrice.setText("$" + room.getPricePerNight() + " per night");
        holder.tvRoomDescription.setText(room.getDescription());
        holder.tvRoomAmenities.setText("Amenities: " + room.getAmenities());
        holder.ivRoomImage.setImageResource(room.getImageResource());
    }

    @Override
    public int getItemCount() {
        return roomList.size();
    }

    static class RoomViewHolder extends RecyclerView.ViewHolder {
        TextView tvRoomName, tvRoomType, tvRoomPrice, tvRoomDescription, tvRoomAmenities;
        ImageView ivRoomImage;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRoomName = itemView.findViewById(R.id.roomName);
            tvRoomType = itemView.findViewById(R.id.roomType);
            tvRoomPrice = itemView.findViewById(R.id.roomPrice);
            tvRoomDescription = itemView.findViewById(R.id.roomDescription);
            tvRoomAmenities = itemView.findViewById(R.id.roomAmenities);
            ivRoomImage = itemView.findViewById(R.id.roomImage);
        }
    }
}
