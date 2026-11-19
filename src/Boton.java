import java.util.ArrayList;
import java.util.List;

public class Boton{
    private String etiqueta;
    //Lista genérica: el botón no sabe nada de las ventanas que lo escuchan
    private List<ObservadorClic> oyentes;

    public Boton(String etiqueta){
        this.etiqueta = etiqueta;
        this.oyentes = new ArrayList<>();
    }
    public void suscribir(ObservadorClic oyente){
        //Evito nulos y duplicados
        if(oyente != null && !oyentes.contains(oyente)){
            oyentes.add(oyente);
        }
    }
    public void desuscribir(ObservadorClic oyente){
        oyentes.remove(oyente);
    }
    //Recorre la lista y avisa a todos los oyentes registrados
    private void notificar(){
        for(ObservadorClic oyente : oyentes){
            oyente.actualizar(etiqueta);
        }
    }
    //Simula que el usuario hizo clic en el botón
    public void hacerClic(){
        System.out.println("\n[Botón '" +etiqueta+ "'] Clic detectado.");
        notificar();
    }
}