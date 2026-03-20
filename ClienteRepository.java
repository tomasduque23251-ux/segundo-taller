package com.ces2.clase1;

import java.util.*;

public class ClienteRepository {

    public static List<Cliente> obtenerClientes(){

        List<Cliente> lista = new ArrayList<>();

        lista.add(new Cliente("Carlos",25,"Bogotá",
                Arrays.asList(new Vehiculo("Toyota",2020,50000), new Vehiculo("Mazda",2018,40000))));

        lista.add(new Cliente("Laura",30,"Medellín",
                Arrays.asList(new Vehiculo("Chevrolet",2019,35000))));

        lista.add(new Cliente("Mateo",22,"Cali",
                new ArrayList<>()));

        lista.add(new Cliente("Sofia",28,"Barranquilla",
                Arrays.asList(new Vehiculo("Kia",2021,60000), new Vehiculo("BMW",2022,120000))));

        // completar hasta 20
        while(lista.size() < 20){
            lista.add(lista.get(0));
        }

        return lista;
    }
}