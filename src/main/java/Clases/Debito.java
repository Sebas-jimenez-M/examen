
package Clases;


public class Debito extends CuentaBase{

    public Debito(double monto) {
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
    public void retirar(double retirar){
        super.monto = super.monto - retirar;

    }
    
    
}
