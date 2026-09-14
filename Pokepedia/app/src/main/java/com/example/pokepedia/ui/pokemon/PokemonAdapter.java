package com.example.pokepedia.ui.pokemon;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.pokepedia.ui.game.GameViewHolder;
import com.example.pokepedia.R;
import com.example.pokepedia.model.Pokemon;

import java.util.ArrayList;
import java.util.List;

public class PokemonAdapter extends RecyclerView.Adapter<PokemonViewHolder>  {

    private List<Pokemon> _pokemons = new ArrayList<>();
    private final OnNoteListener _onNoteListener;

    public PokemonAdapter(List<Pokemon> pokemons, OnNoteListener onNoteListener){
        if (pokemons != null) {
            _pokemons = pokemons;
        }
        _onNoteListener = onNoteListener;
    }

    @NonNull
    @Override
    public PokemonViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        //inflate the indiv item
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.holder,parent,false);

        return new PokemonViewHolder(view, this._onNoteListener);
    }

    @Override
    public void onBindViewHolder(PokemonViewHolder holder, int position) {
        Pokemon pokemon = this._pokemons.get(position);
        String txt = pokemon.id + " " + pokemon.name;
        holder.textView.setText(txt);

        ImageView pokemonImage = holder.pokemonMini;

        Glide.with(pokemonImage.getContext())
                .load("file:///android_asset/mini_pokemons/" + pokemon.id + ".png")
                .error(android.R.drawable.ic_dialog_alert)
                .into(pokemonImage);

    }

    @Override
    public int getItemCount() {
        return _pokemons == null ? 0 : _pokemons.size();
    }

    public interface OnNoteListener{
        void onNoteClick(int position);
    }
}
