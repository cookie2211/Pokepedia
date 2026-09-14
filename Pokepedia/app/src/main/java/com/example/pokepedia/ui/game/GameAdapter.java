package com.example.pokepedia.ui.game;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pokepedia.R;
import com.example.pokepedia.model.Game;
import com.example.pokepedia.model.PokemonGame;

import java.util.ArrayList;
import java.util.List;

public class GameAdapter extends RecyclerView.Adapter<GameViewHolder>{
    private List<Game> _games = new ArrayList<>();
    private final GameAdapter.OnNoteListener _onNoteListener;
    public GameAdapter(List<Game> games, GameAdapter.OnNoteListener onNoteListener){
        if (games != null) {
            _games = games;
        }
        _onNoteListener = onNoteListener;
    }

    @NonNull
    @Override
    public GameViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        //inflate the indiv item
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.holder,parent,false);

        return new GameViewHolder(view, this._onNoteListener);
    }

    @Override
    public void onBindViewHolder( GameViewHolder holder, int position) {
        Game game = this._games.get(position);
        String txt = game.game;
        holder.textView.setText(txt);
    }

    @Override
    public int getItemCount() {
        return _games == null ? 0 : _games.size();
    }

    public interface OnNoteListener{
        void onNoteClick(int position);
    }
}
