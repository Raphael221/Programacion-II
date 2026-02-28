package matematicas;
import java.util.*;
public class EcuacionLineal {
    private double a, b, c, d, e, f;
    private double T;

   public EcuacionLineal(double a, double b, double c, double d, double e, double f) {
        this.a = a; 
        this.b = b; 
        this.c = c; 
        this.d = d; 
        this.e = e;
        this.f = f;
    }

    public boolean TieneSolucion() {  
        this.T = (a * d) - (b * c); 
        return (T != 0); 
    }

    public double getX() { 
        return ((e * d) - (b * f)) / T; 
    } 

    public double getY() { 
        return ((a * f) - (e * c)) / T; 
    }
    public String toString() { 
        return "Respuesta de X: " + getX() + " | Respuesta de Y: " + getY(); 
    }
}
