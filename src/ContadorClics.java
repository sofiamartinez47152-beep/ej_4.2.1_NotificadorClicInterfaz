public class ContadorClics implements ObservadorClic{
    private int totalClics = 0;

    @Override
    public void actualizar(String etiquetaBoton){
        //Otro oyente distinto que lleva la cuenta de cuántas veces se apretó el botón
        totalClics++;
        System.out.println("Contador: El botón '" +etiquetaBoton+ "' fue presionado " +totalClics+ " vez/veces.");
    }
}