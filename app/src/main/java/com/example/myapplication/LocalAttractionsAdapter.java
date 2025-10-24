package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.BaseAdapter;
import java.util.List;

public class LocalAttractionsAdapter extends BaseAdapter {
    private Context context;
    private List<LocalAttraction> attractions;

    public LocalAttractionsAdapter(Context context, List<LocalAttraction> attractions) {
        this.context = context;
        this.attractions = attractions;
    }

    @Override
    public int getCount() { return attractions.size(); }
    @Override
    public Object getItem(int position) { return attractions.get(position); }
    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_local_attraction, parent, false);
        }

        LocalAttraction attraction = attractions.get(position);

        ImageView imageView = convertView.findViewById(R.id.attractionImage);
        TextView nameTextView = convertView.findViewById(R.id.attractionName);
        TextView descTextView = convertView.findViewById(R.id.attractionDescription);
        TextView hoursTextView = convertView.findViewById(R.id.attractionHours);
        TextView contactTextView = convertView.findViewById(R.id.attractionContact);

        imageView.setImageResource(attraction.getImageResourceId());
        nameTextView.setText(attraction.getName());
        descTextView.setText(attraction.getDescription());
        hoursTextView.setText(attraction.getHours());
        contactTextView.setText(attraction.getContact());

        return convertView;
    }
}
