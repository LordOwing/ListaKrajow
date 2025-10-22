package com.example.listakrajow;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView countryRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        countryRecyclerView = findViewById(R.id.countryRecyclerView);


        List<Country> countries = new ArrayList<>();
        countries.add(new Country("Izrael"));
        countries.add(new Country("Chiny"));
        countries.add(new Country("Somalia"));
        countries.add(new Country("Polska"));
        countries.add(new Country("Niemct"));
        countries.add(new Country("Argentyna"));
        countries.add(new Country("Nikaragua"));
        countries.add(new Country("Mechico"));
        countries.add(new Country("Kazachstan"));


        CountryAdapter adapter = new CountryAdapter(countries);


        countryRecyclerView.setAdapter(adapter);
        countryRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}