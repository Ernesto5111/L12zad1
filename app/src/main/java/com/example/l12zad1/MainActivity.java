package com.example.l12zad1;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // 1. Znajdź RecyclerView w layoucie
    private RecyclerView countryRecyclerView = findViewById(R.id.countryRecyclerView);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        countryRecyclerView = findViewById(R.id.countryRecyclerView);

        // 2. Przygotuj źródło danych
        List<Country> users = new ArrayList<>();
        users.add(new Country("Polska"));
        users.add(new Country("Stany Zjednoczone"));
        users.add(new Country("Niemcy"));
        users.add(new Country("Szwecja"));
        users.add(new Country("Nowa Zelandia"));
        users.add(new Country("Australia"));
        users.add(new Country("Szwajcaria"));
        users.add(new Country("Belgia"));
        users.add(new Country("Holandia"));
        users.add(new Country("Japonia"));

        // ... dodaj więcej użytkowników

        // 3. Stwórz Adapter i przekaż mu dane
        CountryAdapter adapter = new CountryAdapter(users);

        // 4. Ustaw Adapter i LayoutManager dla RecyclerView
        countryRecyclerView.setAdapter(adapter);
        countryRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}