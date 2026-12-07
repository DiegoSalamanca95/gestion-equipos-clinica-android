/** Representa un equipo registrado en la clínica y sus datos principales. */
package com.example.gestionequiposclinica.model;

public class Equipo {

    private int id;
    private String nombre;
    private String placa;
    private String serial;
    private String area;
    private String estado;

    public Equipo(int id, String nombre, String placa,
                  String serial, String area, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.placa = placa;
        this.serial = serial;
        this.area = area;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPlaca() {
        return placa;
    }

    public String getSerial() {
        return serial;
    }

    public String getArea() {
        return area;
    }

    public String getEstado() {
        return estado;
    }
}