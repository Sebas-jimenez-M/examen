
package Clases;


public class Ahorro extends CuentaBase{

    public Ahorro(double monto) {
        super(monto);
    }
    
    //usamos la clase eredada
    @Override
    public double informacioncuenta() {
        return  super.monto;
    }
    //usamos el metodo abtractos eredado
    @Override
    public void depositar(double montoAdepositar) {
            super.monto = montoAdepositar + super.monto;
        
    }
    //creamos un metodo propio de la clase
    public void interes(){
        double interes = super.monto*.10 ;
        super.monto = super.monto+interes;
    }

}
