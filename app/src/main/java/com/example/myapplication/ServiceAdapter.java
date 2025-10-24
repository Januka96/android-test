package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ServiceViewHolder> {

    private Context context;
    private List<Service> serviceList;

    public ServiceAdapter(Context context, List<Service> serviceList) {
        this.context = context;
        this.serviceList = serviceList;
    }

    @NonNull
    @Override
    public ServiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_service, parent, false);
        return new ServiceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServiceViewHolder holder, int position) {
        Service service = serviceList.get(position);
        holder.serviceName.setText(service.getName());
        holder.serviceImage.setImageResource(service.getImageResource());

        // On item click, navigate based on service name
        holder.itemView.setOnClickListener(v -> {
            Intent intent;
            switch (service.getName()) {
                case "Room Booking":
                    intent = new Intent(context, RoomBookingActivity.class);
                    break;
                case "Spa Services":
                    intent = new Intent(context, SpaReservationActivity.class);
                    break;
                case "Local Attractions":
                    intent = new Intent(context, LocalAttractionsActivity.class);
                    break;
                case "Restaurant":
                    intent = new Intent(context, RestaurantActivity.class); // Navigate to RestaurantActivity
                    break;
                default:
                    intent = new Intent(context, BookingFormActivity.class);
                    intent.putExtra("serviceName", service.getName());
                    break;
            }
            context.startActivity(intent);
        });
    }



    @Override
    public int getItemCount() {
        return serviceList.size();
    }

    static class ServiceViewHolder extends RecyclerView.ViewHolder {
        TextView serviceName;
        ImageView serviceImage;

        public ServiceViewHolder(@NonNull View itemView) {
            super(itemView);
            serviceName = itemView.findViewById(R.id.service_name);
            serviceImage = itemView.findViewById(R.id.service_image);
        }
    }
}
