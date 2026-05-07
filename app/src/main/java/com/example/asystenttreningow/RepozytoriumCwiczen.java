package com.example.asystenttreningow;

import java.util.ArrayList;

public class RepozytoriumCwiczen {
    private static ArrayList<Cwiczenie> cwiczenia;

    private static void wygenerujCwiczenia(){
        cwiczenia = new ArrayList<>();
        cwiczenia.add(new Cwiczenie("Pompki", "3 x max powtórzeń w 60 sekund"));
        cwiczenia.add(new Cwiczenie("Brzuszki", "3 serie x 10 powtórzeń"));
        cwiczenia.add(new Cwiczenie("Deska", "3 x 60 sekund"));
    }

    public static ArrayList<Cwiczenie> zwrocCwiczenia(){
        if(cwiczenia == null){
            wygenerujCwiczenia();
        }
        return cwiczenia;
    }
    public static void dodajCwiczenie(Cwiczenie cwiczenie){
        cwiczenia.add(cwiczenie);
    }
    public static void usunCwiczenie(int index){
        cwiczenia.remove(index);
    }
}
