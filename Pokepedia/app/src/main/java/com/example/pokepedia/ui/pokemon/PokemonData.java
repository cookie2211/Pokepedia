package com.example.pokepedia.ui.pokemon;

import static android.view.Gravity.CENTER;

import android.graphics.Typeface;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.pokepedia.R;
import com.example.pokepedia.model.Pokemon;
import com.example.pokepedia.model.Types;
import com.google.gson.Gson;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class PokemonData extends Fragment {

    private TextView pokemonId;
    private TextView pokemonName;
    private LinearLayout pokemonTypes;
    private TextView pokemonLocation;
    private TableRow weaknessesRow;
    private TableRow typesRow;

    private LinearLayout pokemonEvolutions;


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
        pokemonTypes = view.findViewById(R.id.Types);
        pokemonLocation = view.findViewById(R.id.Location);
        pokemonEvolutions = view.findViewById(R.id.Evolutions);

        Bundle args = getArguments();
        if (args != null) {

            // ----------- id -----------
            int pokemonIdInt = args.getInt("PokemonId", 0);
            pokemonId.setText(String.valueOf(pokemonIdInt));
            pokemonId.setTextSize(24);
            pokemonId.setGravity(CENTER);

            // ----------- name -----------
            String pokemonNameStr = args.getString("Name", "Nom inconnu");
            pokemonName.setText(pokemonNameStr);
            pokemonName.setTextSize(24);
            pokemonName.setTypeface(null, Typeface.BOLD);
            pokemonName.setGravity(CENTER);

            // ----------- image -----------

            ImageView pokemonImage = view.findViewById(R.id.pokemonImage);

            Glide.with(this)
                    .load("file:///android_asset/pokemons/" + pokemonIdInt + ".png")
                    .error(android.R.drawable.ic_dialog_alert)
                    .into(pokemonImage);

            // ----------- types -----------
            TableRow.LayoutParams params = new TableRow.LayoutParams(250, 250);
            params.setMargins(10, 5, 10, 5);            String pokemonType1Str = args.getString("Types", null);
            if (pokemonType1Str != null){
                ImageView image = new ImageView(requireContext());
                int resourceId = getResources().getIdentifier("type_"+ pokemonType1Str.toLowerCase(), "drawable", requireContext().getPackageName());
                image.setImageResource(resourceId);
                image.setLayoutParams(params);

                pokemonTypes.addView(image);
            }

            if (args.getString("Types2", null) != null){
                String pokemonType2Str = args.getString("Types2");
                ImageView image = new ImageView(requireContext());
                int resourceId = getResources().getIdentifier("type_"+ pokemonType2Str.toLowerCase(), "drawable", requireContext().getPackageName());
                image.setImageResource(resourceId);
                image.setLayoutParams(params);
                pokemonTypes.addView(image);
            }

            // ----------- location -----------

            String location = args.getString("Location");

            if (location == null) {
                pokemonLocation.setText("Localisation inconnue");
            }
            else{
                pokemonLocation.setText(location);
            }

            // ----------- weaknesses -----------
            weaknessesRow = view.findViewById(R.id.weak);
            typesRow = view.findViewById(R.id.TypeName);
            params = new TableRow.LayoutParams(60, 60);
            params.setMargins(0,0, 0, 0);
            int[] weaknesses = args.getIntArray("Weaknesses");
            Types[] types = Types.values();
            if (weaknesses != null){
                for (int i = 0; i<weaknesses.length; i++){
                    ImageView tpRow = new ImageView(requireContext());
                    String nomType = types[i].toString().toLowerCase();
                    int resourceId = getResources().getIdentifier(nomType, "drawable", requireContext().getPackageName());
                    tpRow.setImageResource(resourceId);
                    tpRow.setLayoutParams(params);
                    TextView wkRow = new TextView(requireContext());
                    tpRow.setBackgroundResource(R.drawable.table_cell);
                    wkRow.setBackgroundResource(R.drawable.table_cell);
                    wkRow.setGravity(CENTER);

                    wkRow.setText(String.valueOf(weaknesses[i]));
                    weaknessesRow.addView(wkRow);
                    typesRow.addView(tpRow);
                }

            }

            // ----------- evolutions -----------
            TableRow.LayoutParams paramsEv = new TableRow.LayoutParams(200,200);
            paramsEv.gravity = CENTER;
            ArrayList<Integer> list = args.getIntegerArrayList("Evolutions");
            for (Integer ev: list){
                ImageView imageEv = new ImageView(requireContext());
                Glide.with(this)
                        .load("file:///android_asset/pokemons/" + ev + ".png")
                        .error(android.R.drawable.ic_dialog_alert)
                        .into(imageEv);
                imageEv.setLayoutParams(paramsEv);
                imageEv.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageEv.setOnClickListener(v->{
                    Pokemon pokemon = getPokemonById(ev);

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
                });
                pokemonEvolutions.addView(imageEv);

            }
        }
        return view;
    }

    private Pokemon getPokemonById(int id){
        Pokemon pok = new Pokemon();
        Gson gson = new Gson();
        String jsonGlobal =
                loadJSONFromAsset("pokemons.json");

        Pokemon[] allPokemons =
                gson.fromJson(jsonGlobal, Pokemon[].class);

        for (Pokemon pokemon : allPokemons) {

            if (pokemon.id == id) {

                //pokemon.locations = pokemonGame.locations;

                pok = pokemon;

                break;
            }
        }
        return pok;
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
}