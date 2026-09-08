package com.example.pokepedia;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.example.pokepedia.model.Pokemon;
import com.example.pokepedia.model.Types;

import java.util.ArrayList;

public class PokemonData extends Fragment {

    private TextView pokemonId;
    private TextView pokemonName;
    private TextView pokemonTypes;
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
            int pokemonIdInt = args.getInt("PokemonId", 0);
            pokemonId.setText(String.valueOf(pokemonIdInt));

            String pokemonNameStr = args.getString("Name", "Nom inconnu");
            pokemonName.setText(pokemonNameStr);

            String pokemonTypesStr = "";
            String pokemonType1Str = args.getString("Types", "Type inconnu");
            String pokemonType2Str = "";
            if (args.getString("Types2", null) != null){
                pokemonType2Str = args.getString("Types2");
            }
            pokemonTypesStr = pokemonType1Str + "  " + pokemonType2Str;
            pokemonTypes.setText(pokemonTypesStr);

            String pokemonLocationStr = args.getString("Location", "Localisation inconnue");
            pokemonLocation.setText(pokemonLocationStr);

            weaknessesRow = view.findViewById(R.id.weak);
            typesRow = view.findViewById(R.id.TypeName);
            TableRow.LayoutParams params =
                    new TableRow.LayoutParams(60, 60);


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

                    wkRow.setText(String.valueOf(weaknesses[i]));
                    weaknessesRow.addView(wkRow);
                    typesRow.addView(tpRow);
                }

            }

            String pokemonEvolutionsStr = "";
            ArrayList<String> list = args.getStringArrayList("Evolutions");
                for (String ev: list){
                    pokemonEvolutionsStr += ev + "   ";
                }
            pokemonEvolutions.setText(pokemonEvolutionsStr);
        }
        return view;
    }
}