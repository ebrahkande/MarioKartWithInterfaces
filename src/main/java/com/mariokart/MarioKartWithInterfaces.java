package com.mariokart;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MarioKartWithInterfaces {
    public static void main(String[] args) {
        List<Kart> karts = new ArrayList<Kart>();

        // Create and add the kart at the same time to the karts list
        karts.add( new JetKart("Blue Falcon", 1500, 8) );
        karts.add( new JetKart("Blue Falcon", 2000, 7) );
        karts.add( new StandardKart("Pipe Dream", 750, 8) );
        karts.add( new JetKart("Cloud Jumper", 700, 10) );

        // Loop
        for(Kart currentKart : karts){
            System.out.println(currentKart.toString());
        }


        Collections.sort(karts);

        System.out.println("===============list separator==================");

        for(Kart currentKart : karts){
            System.out.println(currentKart.toString());;
        }
    }
}
