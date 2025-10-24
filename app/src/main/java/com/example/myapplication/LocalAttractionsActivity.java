package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class LocalAttractionsActivity extends AppCompatActivity {

    private ListView attractionListView;
    private ArrayList<LocalAttraction> attractionList;
    private LocalAttractionsAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_local_attractions);

        attractionListView = findViewById(R.id.attractionListView);
        attractionList = new ArrayList<>();

        // Sample attractions
        attractionList.add(new LocalAttraction(
                "Sunset Beach Tour",
                "Experience the breathtaking sunset on a guided tour.",
                "4:00 PM - 7:00 PM",
                "Contact: +123 456 789",
                R.drawable.sunset,
                "https://maps.google.com?q=Sunset+Beach"
        ));

        attractionList.add(new LocalAttraction(
                "Jet Ski Adventure",
                "Feel the thrill of jet skiing on crystal-clear waters.",
                "10:00 AM - 5:00 PM",
                "Contact: +123 555 789",
                R.drawable.jet,
                "https://maps.google.com?q=Jet+Ski+Point"
        ));

        attractionList.add(new LocalAttraction(
                "Fine Dining at SeaView",
                "Enjoy luxury dining with a stunning ocean view.",
                "6:00 PM - 11:00 PM",
                "Contact: +123 987 654",
                R.drawable.privatebeachdinner,
                "https://maps.google.com?q=SeaView+Restaurant"
        ));

        // New: Scuba Diving Experience
        attractionList.add(new LocalAttraction(
                "Scuba Diving Experience",
                "Dive deep and explore the underwater marine world.",
                "9:00 AM - 4:00 PM",
                "Contact: +123 333 222",
                R.drawable.scuba,
                "https://maps.google.com?q=Scuba+Diving+Center"
        ));

        // New: Parasailing Adventure
        attractionList.add(new LocalAttraction(
                "Parasailing Adventure",
                "Soar high above the ocean and enjoy a breathtaking view.",
                "11:00 AM - 5:00 PM",
                "Contact: +123 444 555",
                R.drawable.parasailing,
                "https://maps.google.com?q=Parasailing+Beach"
        ));

        adapter = new LocalAttractionsAdapter(this, attractionList);
        attractionListView.setAdapter(adapter);

        // Open Google Maps when an attraction is clicked
        attractionListView.setOnItemClickListener((parent, view, position, id) -> {
            String locationUrl = attractionList.get(position).getLocationUrl();
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(locationUrl));
            startActivity(mapIntent);
        });
    }
}
