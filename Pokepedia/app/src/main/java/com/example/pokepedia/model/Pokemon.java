package com.example.pokepedia.model;

import java.util.List;

public class Pokemon {
    public int id;
    public String name;
    public Types[] types;
    public int[] weaknesses = new int[18];

    public String location;

    public int evolutionStade;

    public List<String> evolutions;
}
