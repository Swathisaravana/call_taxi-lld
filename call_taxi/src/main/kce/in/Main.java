package main.kce.in;

import entity.kce.in.Taxi;

import java.util.*;

import service.kce.in.Taxiservice;




public class Main {

    public static void main(String[] args) {

        List<Taxi> taxis =
            new ArrayList<>();

        for(int i=1;i<=4;i++)
            taxis.add(new Taxi(i));

        Taxiservice service = new Taxiservice(taxis);

        service.bookTaxi(1,'A','B',9);
        service.bookTaxi(2,'B','D',9);
        service.bookTaxi(3,'B','C',12);

        service.displayTaxiDetails();
    }
}
