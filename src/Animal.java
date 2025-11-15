/**
 * Clase que representa un animal general y que implementa el metodo clone
 * para utilizar el patron prototype.
 * Para este ejercicio no hicimos subclases especificas de cada animal, porque
 * no era taan necesario pues es un ejercicio sencillo que solo nos pide
 * modificar uno o dos atributos.
 */
public class Animal implements AnimalPrototype {

    private String nombre;
    private String especie;
    private String sonido;

    public Animal(String nombre, String especie, String sonido) {
        this.nombre = nombre;
        this.especie = especie;
        this.sonido = sonido;
    }

    @Override
    public AnimalPrototype clone() {
        return new Animal(this.nombre, this.especie, this.sonido);
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSonido() {
        return sonido;
    }

    public void setSonido(String sonido) {
        this.sonido = sonido;
    }

    public void mostrarInformacion() {
        System.out.println("\nEspecie: " + especie);
        System.out.println("Nombre: " + nombre);
        System.out.println("Sonido: " + sonido);
    }
}
