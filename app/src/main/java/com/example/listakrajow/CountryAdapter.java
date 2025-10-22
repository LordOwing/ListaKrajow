package com.example.listakrajow;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.listakrajow.Country;

import java.util.List;

public class CountryAdapter extends RecyclerView.Adapter<CountryAdapter.CountryViewHolder> {

    private List<Country> CountryList;

    public CountryAdapter(List<Country> CountryList) {
        this.CountryList = CountryList;
    }

    // Ta metoda tworzy nowy ViewHolder, gdy RecyclerView go potrzebuje.
    @NonNull
    @Override
    public CountryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_country, parent, false);
        return new CountryViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull CountryViewHolder holder, int position) {
        Country currentCountry = CountryList.get(position);
        holder.NameText.setText(currentCountry.getName());

    }

    @Override
    public int getItemCount() {
        return CountryList.size();
    }


    public static class CountryViewHolder extends RecyclerView.ViewHolder {
        public TextView NameText;


        public CountryViewHolder(@NonNull View itemView) {
            super(itemView);
            NameText = itemView.findViewById(R.id.NameText);

        }
    }
}