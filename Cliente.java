package com.ces2.clase1;

import java.util.List;

public class Cliente {

    private String nombre;
    private int edad;
    private String ciudad;
    private List<Vehiculo> vehiculos;

    public Cliente() {
    }

    public Cliente(String nombre, int edad, String ciudad, List<Vehiculo> vehiculos) {
        this.nombre = nombre;
        this.edad = edad;
        this.ciudad = ciudad;
        this.vehiculos = vehiculos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public void setVehiculos(List<Vehiculo> vehiculos) {
        this.vehiculos = vehiculos;
    }
}