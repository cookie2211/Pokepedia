package com.example.pokepedia.ui.game;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pokepedia.R;
import com.example.pokepedia.model.Game;
import com.example.pokepedia.model.Pokemon;
import com.example.pokepedia.ui.pokemon.PokemonAdapter;
import com.example.pokepedia.ui.pokemon.PokemonData;
import com.example.pokepedia.ui.pokemon.PokemonsList;
import com.google.gson.Gson;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GamesList extends Fragment implements GameAdapter.OnNoteListener{

    private String _json = null;
    private List<Game> _games = new ArrayList<>();
    private RecyclerView recyclerView;

    public GamesList() {
    }

    private String loadJSONFromAsset() {

        String json = null;

        try {
            InputStream is = requireContext()
                    .getAssets()
                    .open("pokedexV2.json");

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
        Game[] games =
                gson.fromJson(_json, Game[].class);

        if (games != null)
        {
            _games = Arrays.asList(games);
        }
        else{
            Log.e("GamesList OnCreate", "ERREUR : JSON file not found !");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        recyclerView = view.findViewById(R.id.Pokemons);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(new GameAdapter(this._games,this));
        return view;
    }

    @Override
    public void onNoteClick(int position) {

        Game game = _games.get(position);

        Gson gson = new Gson();

        String pokemonsJson = gson.toJson(game.pokemons);

        Bundle bundle = new Bundle();
        bundle.putString("Pokemons", pokemonsJson);

        PokemonsList pokemonsList = new PokemonsList();
        pokemonsList.setArguments(bundle);

        requireActivity()
                .getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainerView, pokemonsList)
                .addToBackStack(null)
                .commit();
    }
}
