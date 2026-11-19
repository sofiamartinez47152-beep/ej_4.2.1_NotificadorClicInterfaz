public class VentanaPrincipal implements ObservadorClic{
    private String titulo;

    public VentanaPrincipal(String titulo){
        this.titulo = titulo;
    }
    @Override
    public void actualizar(String etiquetaBoton){
        //Reacción de la ventana cuando recibe el aviso del botón
        System.out.println("Ventana '" +titulo+ "': Ejecutando acción del botón '" +etiquetaBoton+ "'.");
    }
}