package segundamatematicas;

public class EcuacionesCuadraticas {
    private double a,b,c;

public EcuacionesCuadraticas(double a, double b, double c){
    this.a = a;
    this.b = b;
    this.c = c;
}
public double getDiscriminante(){
    return (b * b) - (4 * a * c);
}
public double getRaiz1() { 
    return (-b + Math.sqrt(getDiscriminante())) / (2 * a); 
}
public double getRaiz2() { 
    return (-b - Math.sqrt(getDiscriminante())) / (2 * a);
    } 

@Override
public String toString() {
    return String.format("%.2fx^2 + %.2fx + %.2f = 0", a, b, c);
}



}

