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

public class SpaAdapter extends RecyclerView.Adapter<SpaAdapter.SpaViewHolder> {

    private Context context;
    private List<SpaModel> spaList;

    public SpaAdapter(Context context, List<SpaModel> spaList) {
        this.context = context;
        this.spaList = spaList;
    }

    @NonNull
    @Override
    public SpaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_spa, parent, false);
        return new SpaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SpaViewHolder holder, int position) {
        SpaModel spaModel = spaList.get(position);

        holder.tvServiceName.setText(spaModel.getName());
        holder.tvServicePrice.setText(spaModel.getPrice());
        holder.tvServiceTime.setText(spaModel.getTime());
        holder.ivServiceImage.setImageResource(spaModel.getImageResource());

        holder.btnBookNow.setOnClickListener(v -> {
            // Create intent and pass data
            Intent intent = new Intent(context, BookingSuccessActivity.class);

            context.startActivity(intent);
        });
    }




    @Override
    public int getItemCount() {
        return spaList.size();
    }

    public static class SpaViewHolder extends RecyclerView.ViewHolder {
        TextView tvServiceName, tvServicePrice, tvServiceTime;
        ImageView ivServiceImage;
        Button btnBookNow; // Ensure this exists

        public SpaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvServiceName = itemView.findViewById(R.id.tvServiceName);
            tvServicePrice = itemView.findViewById(R.id.tvServicePrice);
            tvServiceTime = itemView.findViewById(R.id.tvServiceTime);
            ivServiceImage = itemView.findViewById(R.id.ivServiceImage);
            btnBookNow = itemView.findViewById(R.id.btnBookNow); // Ensure correct ID
        }
    }
}
