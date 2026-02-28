package Estadistica;

public class PrincipalEst {

public static void main(String[] args) {
    Estadisticas est = new Estadisticas(10); // pedir 5 números
    est.leerNumeros();

    System.out.println("Promedio: " + est.promedio());
    System.out.println("Desviacion estandar: " + est.desviacionEstandar());
}


    
}
