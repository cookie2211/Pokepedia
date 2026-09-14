package com.example.pokepedia;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.pokepedia.model.Pokemon;

import java.util.ArrayList;
import java.util.List;

public class PokemonAdapter extends RecyclerView.Adapter<PokemonAdapter.ViewHolder>  {

    private List<Pokemon> _pokemons = new ArrayList<>();
    private final OnNoteListener _onNoteListener;
    public PokemonAdapter(List<Pokemon> pokemons, OnNoteListener onNoteListener){
        if (pokemons != null) {
            _pokemons = pokemons;
        }
        _onNoteListener = onNoteListener;
    }


    public static class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{
        TextView textView;
        ImageView pokemonMini;
        OnNoteListener onNoteListener;

        public ViewHolder(View view,OnNoteListener onNoteListener){
            super(view);
            this.textView = (TextView) view.findViewById(R.id.item);
            this.pokemonMini = (ImageView) view.findViewById(R.id.pokemonMini);
            this.onNoteListener = onNoteListener;
            view.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {
            this.onNoteListener.onNoteClick(getAdapterPosition());
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder( ViewGroup parent, int viewType) {
        //inflate the indiv item
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.holder,parent,false);

        return new ViewHolder(view, this._onNoteListener);
    }

    @Override
    public void onBindViewHolder( PokemonAdapter.ViewHolder holder, int position) {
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
