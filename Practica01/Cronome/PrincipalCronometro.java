package Cronome;
public class PrincipalCronometro {
public static void main(String[] args) throws InterruptedException {
    Cronometro crono = new Cronometro();
    System.out.println("Cronometro iniciado: " + crono.getinicia());

    // Simulamos una espera de 5 segundos
    Thread.sleep(5000);

    crono.detener();
    System.out.println("Cronometro detenido: " + crono.gettermina());
    System.out.println("MiliSegundos transcurridos: " + crono.lapsoDeTiempo());
}

    
}
