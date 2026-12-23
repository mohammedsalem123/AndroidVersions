package com.example.androidversions;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private final List<AndroidVersion> versionList = new ArrayList<>();
    private AndroidVersionAdapter adapter;
    private boolean sortByAlpha = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recyclerView = findViewById(R.id.recyclerVersions);
        Button btnSort = findViewById(R.id.btnSort);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        loadVersions();

        adapter = new AndroidVersionAdapter(versionList);
        recyclerView.setAdapter(adapter);

        btnSort.setOnClickListener(v -> {
            if (sortByAlpha) {
                Collections.sort(versionList, Comparator.comparing(a -> a.codeName));
                btnSort.setText("Sort: Version Desc");
            } else {
                Collections.sort(versionList, (a, b) ->
                        Double.compare(parseMajorVersion(b.version), parseMajorVersion(a.version)));
                btnSort.setText("Sort: A-Z");
            }
            sortByAlpha = !sortByAlpha;
            adapter.notifyDataSetChanged();
        });
    }

    private double parseMajorVersion(String version) {
        String firstPart = version.split("-")[0].trim();
        String[] parts = firstPart.split("\\.");
        try {
            if (parts.length >= 2) {
                return Double.parseDouble(parts[0] + "." + parts[1]);
            }
            return Double.parseDouble(firstPart);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private void loadVersions() {
        versionList.add(new AndroidVersion(R.drawable.ic_android_donut, "Donut", "1.6"));
        versionList.add(new AndroidVersion(R.drawable.ic_android_eclair, "Éclair", "2.0-2.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_android_froyo, "Froyo", "2.2-2.2.3"));
        versionList.add(new AndroidVersion(R.drawable.ic_android_gingerbread, "Gingerbread", "2.3-2.3.7"));
        versionList.add(new AndroidVersion(R.drawable.ic_android_honeycomb, "Honeycomb", "3.0-3.2.6"));
        versionList.add(new AndroidVersion(R.drawable.ic_android_ics, "Ice Cream Sandwich", "4.0-4.0.4"));
        versionList.add(new AndroidVersion(R.drawable.ic_android_jellybean, "Jelly Bean", "4.1-4.3.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_android_kitkat, "KitKat", "4.4-4.4.4"));
        versionList.add(new AndroidVersion(R.drawable.ic_android_lollipop, "Lollipop", "5.0-5.1.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_android_marshmallow, "Marshmallow", "6.0-6.0.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_android_nougat, "Nougat", "7.0-7.1.2"));
        versionList.add(new AndroidVersion(R.drawable.ic_android_oreo, "Oreo", "8.0-8.1"));
    }
}