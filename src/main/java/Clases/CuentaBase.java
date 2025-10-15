package Clases;

public abstract class CuentaBase /*implements Cuentas*/{
    
    double monto;

    public CuentaBase(double monto) {
        this.monto = monto;
    }
    
     public abstract void depositar (double montoAdepositar);
    public abstract double  informacioncuenta();
    
    //iniciamos las clases y metodos abstractos que seran eredados  
    
    }

