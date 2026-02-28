
package matematicas;
import java.util.*;
public class principal {

public static void main(String[] args) {
     
     Scanner sc = new Scanner(System.in); 
     System.out.print("Introduce a: "); 
     double a = sc.nextDouble(); 
     System.out.print("Introduce b: "); 
     double b = sc.nextDouble(); 
     System.out.print("Introduce c: "); 
     double c = sc.nextDouble(); 
     System.out.print("Introduce d: "); 
     double d = sc.nextDouble(); 
     System.out.print("Introduce e: "); 
     double e = sc.nextDouble(); 
     System.out.print("Introduce f: "); 
     double f = sc.nextDouble();
    
     EcuacionLineal ecuacion = new EcuacionLineal(a,b,c,d,e,f);
    
    if (ecuacion.TieneSolucion()) {
        System.out.println(ecuacion);
    } else {
        System.out.println("La ecuacion no tiene solucion.");
    }
}

    
}
