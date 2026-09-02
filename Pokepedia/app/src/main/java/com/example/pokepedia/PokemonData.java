package com.example.pokepedia;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.pokepedia.model.Pokemon;

public class PokemonData extends Fragment {

    private TextView pokemonId;
    private TextView pokemonName;

    public PokemonData() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_pokemon_data, container, false);
        pokemonId = view.findViewById(R.id.PokemonId);
        pokemonName = view.findViewById(R.id.name);

        Bundle args = getArguments();
        if (args != null) {
            int pokemonIdInt = args.getInt("PokemonId", 0);
            pokemonId.setText(String.valueOf(pokemonIdInt));

            String pokemonNameStr = args.getString("Name", "Nom inconnu");
            pokemonName.setText(pokemonNameStr);
        }
        return view;
    }
}