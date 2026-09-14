package com.example.pokepedia.ui.pokemon;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.pokepedia.R;
import com.example.pokepedia.model.Pokemon;
import com.example.pokepedia.model.PokemonGame;
import com.google.gson.Gson;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PokemonsList extends Fragment implements PokemonAdapter.OnNoteListener {

    private String _json = null;
    private List<Pokemon> _pokemons = new ArrayList<>();
    private RecyclerView recyclerView;

    public PokemonsList() {
    }

    private String loadJSONFromAsset(String file) {

        String json = null;

        try {
            InputStream is = requireContext()
                    .getAssets()
                    .open(file);

            int size = is.available();

            byte[] buffer = new byte[size];

            is.read(buffer);

            is.close();

            json = new String(buffer, "UTF-8");

        } catch (IOException e) {
            e.printStackTrace();
        }

        return json;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Gson gson = new Gson();

        // -----------------------------
        // 1. Récupérer les Pokémon du jeu
        // -----------------------------

        String pokemonsJson =
                getArguments().getString("Pokemons");

        PokemonGame[] pokemonsGame =
                gson.fromJson(pokemonsJson, PokemonGame[].class);


        // -----------------------------
        // 2. Charger le JSON global
        // -----------------------------

        String jsonGlobal =
                loadJSONFromAsset("pokemons.json");

        Pokemon[] allPokemons =
                gson.fromJson(jsonGlobal, Pokemon[].class);


        // -----------------------------
        // 3. Faire la correspondance
        // -----------------------------

        if (pokemonsGame != null && allPokemons != null) {

            for (PokemonGame pokemonGame : pokemonsGame) {

                for (Pokemon pokemon : allPokemons) {

                    if (pokemon.id == pokemonGame.globalId) {

                        pokemon.locations = pokemonGame.locations;

                        _pokemons.add(pokemon);

                        break;
                    }
                }
            }
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        recyclerView = view.findViewById(R.id.Pokemons);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(new PokemonAdapter(this._pokemons,this));
        return view;
    }

    @Override
    public void onNoteClick(int position) {

        Pokemon pokemon = _pokemons.get(position);

        Bundle bundle = new Bundle();
        bundle.putInt("PokemonId", pokemon.id);
        bundle.putString("Name", pokemon.name);
        bundle.putString("Types", pokemon.types[0].toString());
        if (pokemon.types.length > 1) {
            bundle.putString("Types2", pokemon.types[1].toString());
        }
        if (pokemon.locations != null && !pokemon.locations.isEmpty()) {
            bundle.putStringArrayList("Location", new ArrayList<>(pokemon.locations));
        }
        bundle.putIntArray("Weaknesses", pokemon.weaknesses);


        if (pokemon.locations != null && !pokemon.locations.isEmpty()) {
            bundle.putString(
                    "Location",
                    String.join(", ", pokemon.locations)
            );
        }
        if (pokemon.evolutions != null) {
            bundle.putIntegerArrayList(
                    "Evolutions",
                    new ArrayList<Integer>(pokemon.evolutions)
            );
        }

        // Création du fragment de détails
        PokemonData pokemonData = new PokemonData();

        // Transmission des données
        pokemonData.setArguments(bundle);

        // Navigation vers le fragment
        requireActivity()
                .getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainerView, pokemonData)
                .addToBackStack(null)
                .commit();
    }
}