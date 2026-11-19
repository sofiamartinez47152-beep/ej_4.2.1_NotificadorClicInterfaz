public class Main {
    public static void main(String[] args){
        Boton botonGuardar = new Boton("Guardar");
        //Creo los observadores
        ObservadorClic ventana = new VentanaPrincipal("Editor de Documentos");
        ObservadorClic contador = new ContadorClics();
        //Los registro en el botón
        botonGuardar.suscribir(ventana);
        botonGuardar.suscribir(contador);
        //Simulo clics: ambos oyentes reciben el aviso automáticamente
        botonGuardar.hacerClic();
        botonGuardar.hacerClic();
        //Saco el contador de la lista
        botonGuardar.desuscribir(contador);
        //Ahora solo se entera la ventana principal
        botonGuardar.hacerClic();
    }
}