
package com.mycompany.registrodeenvio;
import com.mycompany.registrodeenvio.Producto;
import com.mycompany.registrodeenvio.Perecedero;
import com.mycompany.registrodeenvio.Noperecedero;

public class Envio {
    private String Origen;
    private String Destino;
    private double Distancia;
    private String TipoCliente;
    private Producto pro;
    private double costoenvio;

    public Envio(String Origen, String Destino, double Distancia) {
        this.Origen = Origen;
        this.Destino = Destino;
        this.Distancia = Distancia;
        
        Producto pro = new Perecedero();
        
    }
    
    

    public void setOrigen(String Origen) {
        this.Origen = Origen;
    }

    public void setDestino(String Destino) {
        this.Destino = Destino;
    }

    public void setDistancia(double Distancia) {
        this.Distancia = Distancia;
    }

    public String getOrigen() {
        return Origen;
    }

    public String getDestino() {
        return Destino;
    }

    public double getDistancia() {
        return Distancia;
    }
    
    public void TipoCliente(String TipoCliente){
        this.TipoCliente = TipoCliente;
    }
    
    public void calcularCostEnvio( Producto pro){
        
    
        if (Distancia > 500){
           
        costoenvio = pro.getCostBase() * 0.10;
        }
        else if (Distancia > 1000) {
             
          costoenvio = pro.getCostBase() * 0.20;
         }
            
        
    
    }

 public double calcularTotal(double costototal){
     if (TipoCliente.equals("Vip")){
         costototal = costoenvio/0.10;
     }
         else if (TipoCliente.equals("Frecuente")){
             costototal = costoenvio/0.05;
         }
     
     return costototal;
 }
    


    
}
