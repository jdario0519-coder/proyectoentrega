
package com.mycompany.registrodeenvio;

public class Perecedero extends Producto {
    private double perecedero = 1500;
    private String TipoRefrigerante;
    private double Temperatura; 

    @Override
    public double CalcularCostBase() {
        if (TipoProducto.equalsIgnoreCase ("Perecedero")){
       CostBase = Pesokg * perecedero;
    }
        return 0;
   
    }
    
    public double getCostoBase(){
        return CostBase;
    }
}
