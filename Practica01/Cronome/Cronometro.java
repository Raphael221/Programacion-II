
package Cronome;
import java.time.Duration;
import java.time.LocalTime;
public class Cronometro {
    private LocalTime termina;
    private LocalTime inicia; 
public Cronometro(){
    this.inicia = LocalTime.now();
    this.termina = termina;
}
public LocalTime getinicia(){
    return this.inicia;
    
}
public void detener(){
    this.termina = LocalTime.now();
}
public LocalTime gettermina(){
    return this.termina;
}
public long lapsoDeTiempo() { 
    if (termina != null) { 
        return Duration.between(inicia, termina).getNano(); } 
    else { 
        return Duration.between(inicia, LocalTime.now()).getNano(); 
}
}



public String toString(){
    return "La hora inicia: " + this.inicia + (termina != null ? " | La hora termina: " + this.termina : "");
}
}
