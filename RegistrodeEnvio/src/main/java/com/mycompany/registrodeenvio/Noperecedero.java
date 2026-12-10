package com.mycompany.registrodeenvio;

public class Noperecedero extends Producto{
    private double Noperecedero = 1000;
    private double Ancho;
    private String TipoMaterial;

    public void setAncho(double Ancho) {
        this.Ancho = Ancho;
    
    }
    public void setTipoMaterial(String TipoMaterial) {
        this.TipoMaterial = TipoMaterial;
    }

    @Override
    
    public double CalcularCostBase() {
           if (TipoProducto.equalsIgnoreCase ("Nopercedero")){
       CostBase = Pesokg * Noperecedero;
    }
        return 0;
   
    }
     public double getCostoBase(){
        return CostBase;
    }
    }
    
   
    

