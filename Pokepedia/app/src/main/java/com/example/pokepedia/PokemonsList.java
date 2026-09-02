package com.example.pokepedia;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.pokepedia.model.Pokemon;
import com.google.gson.Gson;

import org.json.JSONArray;

import java.io.Console;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PokemonsList extends Fragment implements PokemonAdapter.OnNoteListener {

    private String _json = null;
    private List<Pokemon> _pokemons = new ArrayList<>();
    private RecyclerView recyclerView;

    public PokemonsList() {
    }

    private String loadJSONFromAsset() {

        String json = null;

        try {
            InputStream is = requireContext()
                    .getAssets()
                    .open("pokedexV1.json");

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
        _json = loadJSONFromAsset();
        Pokemon[] pokemons =
                gson.fromJson(_json, Pokemon[].class);

        if (pokemons != null)
        {
            _pokemons = Arrays.asList(pokemons);
        }
        else{
            Log.e("PokemonList OnCreate", "ERREUR : JSON file not found !");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_pokemons_list, container, false);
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
        if (pokemon.types[1] != null){
            bundle.putString("Types2", pokemon.types[1].toString());
        }
        bundle.putString("Location", pokemon.location);
        bundle.putIntArray("Weaknesses", pokemon.weaknesses);


        if (pokemon.evolutions != null) {
            bundle.putStringArrayList(
                    "Evolutions",
                    new ArrayList<>(pokemon.evolutions)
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