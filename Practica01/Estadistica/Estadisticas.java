package Estadistica;
import java.util.*;
public class Estadisticas {
    protected int cuenta;
    protected double[] numeros;
    Scanner sc = new Scanner(System.in);
public Estadisticas(int cuenta){
    this.cuenta = cuenta;
    this.numeros = new double[cuenta];
    
}
public void leerNumeros() { 
 for (int i = 0; i < this.cuenta; i++) { 
    System.out.print("Introduce el numero " + (i+1) + ": "); 
numeros[i] = sc.nextDouble(); 
} 
}
public double promedio() { 
    double suma = 0; 
for (int i = 0; i < this.cuenta; i++) { 
    suma += numeros[i]; } 
return suma / this.cuenta; 
}
public double desviacionEstandar() { 
    double media = promedio(); 
    double sumaCuadrados = 0; 
for (int i = 0; i < this.cuenta; i++) { 
    sumaCuadrados += Math.pow(numeros[i] - media, 2); } 
return Math.sqrt(sumaCuadrados / this.cuenta); 
}
    
    
    
}
/*
public Estadisticas(double cuenta){
    
 
    double a, double b, double c, double d, double e, double f, double g, double h, double i, double j
    this.a = a;
    this.b = b;
    this.c = c;
    this.d = d;
    this.e = e;
    this.f = f;
    this.g = g;
    this.h = h;
    this.i = i;
    this.j = j;

 
}
*/