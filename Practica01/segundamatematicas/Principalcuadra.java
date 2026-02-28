
package segundamatematicas;
import java.util.*;
public class Principalcuadra {

public static void main(String[] args) {
     Scanner sc = new Scanner(System.in); 
     System.out.print("Introduce a: "); 
     double a = sc.nextDouble(); 
     System.out.print("Introduce b: "); 
     double b = sc.nextDouble(); 
     System.out.print("Introduce c: "); 
     double c = sc.nextDouble();
     
    EcuacionesCuadraticas ra = new EcuacionesCuadraticas(a,b,c);
    
    System.out.println("Discriminante: " + ra.getDiscriminante());
    if (ra.getDiscriminante() > 0) {
        System.out.println("La ecuacion tiene dos raices: " );
        System.out.println("primera raiz"+ ra.getRaiz1() + " | segunda raiz: "+ra.getRaiz2());
    } else if(ra.getDiscriminante() == 0){
        System.out.println(ra.getRaiz1());
    }else {
        System.out.println("La ecuacion no tiene raices");
    }
}
}
