
package sjjm.examen;

import Clases.*;
import java.util.Scanner;

public class MexBank {

    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        
        System.out.println("Que cuenta quiere consultar"
                + "\ncredito"
                + "\nDebito"
                + "\nInversion");
        int r = sc.nextInt();
        double monto;
        int rin;
        int aku = 0;
        int rino = 5 ;
        while (aku != 4){
        switch (r) {
                case 1:
                    
                        
                    
                    double deuda;
                    System.out.println("Monto?");
                    monto = sc.nextDouble();
                    System.out.println("Deuda?");
                    deuda = sc.nextDouble();
                    
                    Credito c = new Credito(deuda,monto);
                    
                    while (rino != 4 ) {
                    System.out.println("Que desea hacer"
                            + "\n1 = info"
                            + "\n2 = deposito"
                            + "\n3 = interes"
                            + "\n4 =salir");
                     rin = sc.nextInt();
                     
                     switch (rin) {
                        case 1:
                            System.out.println( "$"+  c.informacioncuenta());
                            break;
                        case 2:
                            System.out.println("Cuanto desea depositar?");
                            double mondepo = sc.nextDouble();
                            c.depositar(mondepo);
                            break;
                        case 3:
                            c.interes();
                            break;
                            case 4:
                            rino = 4;
                            break;
                        default:
                            throw new AssertionError();
                    }
                    }
                    
                    
                break;
                case 2:
                    
                    
                        
                    
                    
                    System.out.println("Monto?");
                    monto = sc.nextDouble();
                    
                    Debito d = new Debito(monto);
                    
                    
                    while (rino != 4) {
                    System.out.println("Que desea hacer"
                            + "\n1 = info"
                            + "\n2 = deposito"
                            + "\n3 = retirar"
                            + "\n4 =salir");
                     rin = sc.nextInt();
                     
                     switch (rin) {
                        case 1:
                            System.out.println( "$"+d.informacioncuenta());
                            break;
                        case 2:
                            System.out.println("Cuanto desea depositar?");
                            double mondepo = sc.nextDouble();
                            d.depositar(mondepo);
                            break;
                        case 3:
                            System.out.println("Monto a retirar");
                            double retiro = sc.nextDouble();
                            
                            d.retirar(retiro);
                            break;
                            case 4:
                            rino = 4;
                            break;
                        default:
                            throw new AssertionError();
                    }
                    }
                
                break;
                case 3:
                    
                    System.out.println("Monto?");
                    monto = sc.nextDouble();
                    
                    Ahorro a = new Ahorro(monto);
                    
                    
                    while (rino != 4) {
                    System.out.println("Que desea hacer"
                            + "\n1 = info"
                            + "\n2 = deposito"
                            + "\n3 = Interes"
                            + "\n4 =salir");
                     rin = sc.nextInt();
                     
                     switch (rin) {
                        case 1:
System.out.println( "$"+a.informacioncuenta());                            break;
                        case 2:
                            System.out.println("Cuanto desea depositar?");
                            double mondepo = sc.nextDouble();
                            a.depositar(mondepo);
                            break;
                        case 3:
                            
                            a.interes();
           
                            break;
                            case 4:
                            rino = 4;
                            break;
                        default:
                            throw new AssertionError();
                    }
                    }
                
                break;
                case 4:
                aku = 4;
                break;
            default:
                throw new AssertionError();
        }
        }
      
    }
}
