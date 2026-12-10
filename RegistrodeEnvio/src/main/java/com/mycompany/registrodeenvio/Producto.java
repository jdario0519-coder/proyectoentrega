package com.mycompany.registrodeenvio;

public abstract class Producto {
    protected String TipoProducto;
    protected String TipoContenedor;
    protected double Pesokg;
    public double CostBase=0;

    public void setTipoProducto(String TipoProducto) {
        this.TipoProducto = TipoProducto;
    }

    public void setTipoContenedor(String TipoContenedor) {
        this.TipoContenedor = TipoContenedor;
    }

    public void setPeso(double Pesokg) {
        this.Pesokg = Pesokg;
    }

    public String getTipoProducto() {
        return TipoProducto;
    }

    public String getTipoContenedor() {
        return TipoContenedor;
    }

    public double getPesokg() {
        return Pesokg;
    }

    public abstract double CalcularCostBase();

    public double getCostBase() {
        return CostBase;
    }
    
    
}

