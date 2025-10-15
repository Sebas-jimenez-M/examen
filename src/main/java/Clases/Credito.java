/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;


public class Credito extends CuentaBase{
    private double deuda;

    public Credito(double deuda, double monto) {
        super(monto);
        this.deuda = deuda;
    }

    //usamos el metodo abtractos eredado
    @Override
    public double informacioncuenta() {
        double montot = super.monto-this.deuda;
        
        if (monto > deuda){
            this.deuda = 0;
        }
        
        return montot;

    }
//usamos las clases abtractas declaradas
    
    //usamos el metodo abtractos eredado

    @Override
    public void depositar(double montoAdepositar) {
            super.monto = montoAdepositar + super.monto;
        
    }
    //creamos un metodo propio de la clase
    public void interes(){
        double interes = deuda*.15 ;
        deuda = deuda+interes;
    }

        
    }
    
    
    
    
    
    

