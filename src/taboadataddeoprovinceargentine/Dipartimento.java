/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taboadataddeoprovinceargentine;

/**
 *
 * @author taboada.taddeo
 */
public class Dipartimento {
    // Attributi
    private String nome;
    private String tipo;
    private double lat_centro;
    private double lon_centro;

    public Dipartimento(String nome, String tipo, double lat_centro, double lon_centro) {
        this.nome = nome;
        this.tipo = tipo;
        this.lat_centro = lat_centro;
        this.lon_centro = lon_centro;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    public double getLat_centro() {
        return lat_centro;
    }

    public double getLon_centro() {
        return lon_centro;
    }
    
    
}
