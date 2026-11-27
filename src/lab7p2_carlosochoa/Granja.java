/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7p2_carlosochoa;

import java.util.ArrayList;

/**
 *
 * @author USUARIO
 */
public class Granja {
    private int dinero;
    private int diaActual;
    private int gastosSemillas;
    private int ingresosVenta;
    private ArrayList<Cultivo> listaCultivo = new ArrayList<>();
    private ArrayList<Parcela> listaParcela = new ArrayList<>();

    public Granja(int dinero, int diaActual, int gastosSemillas, int ingresosVenta) {
        this.dinero = dinero;
        this.diaActual = diaActual;
        this.gastosSemillas = gastosSemillas;
        this.ingresosVenta = ingresosVenta;
    }

    public int getDinero() {
        return dinero;
    }

    public void setDinero(int dinero) {
        this.dinero = dinero;
    }

    public int getDiaActual() {
        return diaActual;
    }

    public void setDiaActual(int diaActual) {
        this.diaActual = diaActual;
    }

    public int getGastosSemillas() {
        return gastosSemillas;
    }

    public void setGastosSemillas(int gastosSemillas) {
        this.gastosSemillas = gastosSemillas;
    }

    public int getIngresosVenta() {
        return ingresosVenta;
    }

    public void setIngresosVenta(int ingresosVenta) {
        this.ingresosVenta = ingresosVenta;
    }

    public ArrayList<Cultivo> getListaCultivo() {
        return listaCultivo;
    }

    public void setListaCultivo(ArrayList<Cultivo> listaCultivo) {
        this.listaCultivo = listaCultivo;
    }

    public ArrayList<Parcela> getListaParcela() {
        return listaParcela;
    }

    public void setListaParcela(ArrayList<Parcela> listaParcela) {
        this.listaParcela = listaParcela;
    }
    
    
    
}
