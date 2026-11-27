/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7p2_carlosochoa;

/**
 *
 * @author USUARIO
 */
public class Cultivo {
    private String nombre;
    private int costoSemilla;
    private int diasCrecimiento;
    private int unidadesCosecha;
    private int precioVenta;
    private int cantDisponible;
    private int cantVendida;

    public Cultivo(String nombre, int costoSemilla, int diasCrecimiento, int unidadesCosecha, int precioVenta, int cantDisponible, int cantVendida) {
        this.nombre = nombre;
        this.costoSemilla = costoSemilla;
        this.diasCrecimiento = diasCrecimiento;
        this.unidadesCosecha = unidadesCosecha;
        this.precioVenta = precioVenta;
        this.cantDisponible = cantDisponible;
        this.cantVendida = cantVendida;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCostoSemilla() {
        return costoSemilla;
    }

    public void setCostoSemilla(int costoSemilla) {
        this.costoSemilla = costoSemilla;
    }

    public int getDiasCrecimiento() {
        return diasCrecimiento;
    }

    public void setDiasCrecimiento(int diasCrecimiento) {
        this.diasCrecimiento = diasCrecimiento;
    }

    public int getUnidadesCosecha() {
        return unidadesCosecha;
    }

    public void setUnidadesCosecha(int unidadesCosecha) {
        this.unidadesCosecha = unidadesCosecha;
    }

    public int getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(int precioVenta) {
        this.precioVenta = precioVenta;
    }

    public int getCantDisponible() {
        return cantDisponible;
    }

    public void setCantDisponible(int cantDisponible) {
        this.cantDisponible = cantDisponible;
    }

    public int getCantVendida() {
        return cantVendida;
    }

    public void setCantVendida(int cantVendida) {
        this.cantVendida = cantVendida;
    }
    
    
    
}
