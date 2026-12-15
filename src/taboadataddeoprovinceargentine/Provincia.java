/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taboadataddeoprovinceargentine;

import java.util.*;

/**
 *
 * @author taboada.taddeo
 */
public class Provincia {
    // Attributi
    private String nome;
    private String nome_completo;
    private double lat_centro;
    private double lon_centro;
    private List<Dipartimento> dipartimenti;

    public Provincia(String nome, String nome_completo, double lat_centro, double lon_centro, List<Dipartimento> dipartimenti) {
        this.nome = nome;
        this.nome_completo = nome_completo;
        this.lat_centro = lat_centro;
        this.lon_centro = lon_centro;
        this.dipartimenti = dipartimenti;
    }

    public String getNome() {
        return nome;
    }

    public String getNome_completo() {
        return nome_completo;
    }

    public double getLat_centro() {
        return lat_centro;
    }

    public double getLon_centro() {
        return lon_centro;
    }

    public List<Dipartimento> getDipartimenti() {
        return dipartimenti;
    }
    
}
