package com.example.pokepedia.ui.pokemon;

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
import com.example.pokepedia.model.Types;

import java.util.ArrayList;

public class PokemonData extends Fragment {

    private TextView pokemonId;
    private TextView pokemonName;
    private LinearLayout pokemonTypes;
    private TextView pokemonLocation;
    private TableRow weaknessesRow;
    private TableRow typesRow;

    private TextView pokemonEvolutions;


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
            pokemonId.setGravity(Gravity.CENTER);

            // ----------- name -----------
            String pokemonNameStr = args.getString("Name", "Nom inconnu");
            pokemonName.setText(pokemonNameStr);
            pokemonName.setTextSize(24);
            pokemonName.setTypeface(null, Typeface.BOLD);
            pokemonName.setGravity(Gravity.CENTER);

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
            //params.setMargins(2, 2, 2, 2); si un jour je veux des marges dans le tableau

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
                    wkRow.setGravity(Gravity.CENTER);

                    wkRow.setText(String.valueOf(weaknesses[i]));
                    weaknessesRow.addView(wkRow);
                    typesRow.addView(tpRow);
                }

            }

            // ----------- evolutions -----------

            String pokemonEvolutionsStr = "";
            ArrayList<Integer> list = args.getIntegerArrayList("Evolutions");
                for (Integer ev: list){
                    pokemonEvolutionsStr += ev.toString() + "   ";
                }
            pokemonEvolutions.setText(pokemonEvolutionsStr);
        }
        return view;
    }
}