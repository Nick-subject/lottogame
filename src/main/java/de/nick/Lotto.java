package de.nick;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Lotto {
    public static ArrayList<Integer> createNumbers(){
        ArrayList<Integer> lottoNumbers = new ArrayList<>();
        int number;
       while(lottoNumbers.size() < 6){
           number = (int)(Math.random()*49)+1;
           if(!lottoNumbers.contains(number)){
               lottoNumbers.add(number);
           }
       }
        return lottoNumbers;
    }

}
