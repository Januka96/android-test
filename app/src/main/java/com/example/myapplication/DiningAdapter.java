package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DiningAdapter extends RecyclerView.Adapter<DiningAdapter.ViewHolder> {

    private Context context;
    private List<DiningOption> diningOptions;
    private DiningOptionSelectedListener listener;

    public DiningAdapter(Context context, List<DiningOption> diningOptions, DiningOptionSelectedListener listener) {
        this.context = context;
        this.diningOptions = diningOptions;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_dining_option, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DiningOption diningOption = diningOptions.get(position);

        // Set the dining data to the views
        holder.diningName.setText(diningOption.getName());
        holder.diningDescription.setText(diningOption.getDescription());
        holder.diningPrice.setText("$" + diningOption.getPrice());
        holder.diningImage.setImageResource(diningOption.getImageResource());

        // Handle the "Book Now" button click
        holder.bookNowButton.setOnClickListener(v -> listener.onDiningOptionSelected(diningOption));
    }

    @Override
    public int getItemCount() {
        return diningOptions.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView diningImage;
        TextView diningName, diningDescription, diningPrice;
        Button bookNowButton;

        public ViewHolder(View itemView) {
            super(itemView);
            diningImage = itemView.findViewById(R.id.ivDiningImage);
            diningName = itemView.findViewById(R.id.tvDiningName);
            diningDescription = itemView.findViewById(R.id.tvDiningDescription);
            diningPrice = itemView.findViewById(R.id.tvDiningPrice);
            bookNowButton = itemView.findViewById(R.id.btnBookNow);
        }
    }

    // Interface for handling "Book Now" button clicks
    public interface DiningOptionSelectedListener {
        void onDiningOptionSelected(DiningOption diningOption);
    }
}
