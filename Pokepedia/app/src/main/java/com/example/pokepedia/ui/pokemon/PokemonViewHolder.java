package com.example.pokepedia.ui.pokemon;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.pokepedia.R;

public class PokemonViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener{
    TextView textView;
    ImageView pokemonMini;
    PokemonAdapter.OnNoteListener onNoteListener;

    public PokemonViewHolder(View view, PokemonAdapter.OnNoteListener onNoteListener){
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
