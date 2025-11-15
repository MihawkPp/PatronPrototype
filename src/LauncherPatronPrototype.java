/**
 * Clase LauncherPatronPrototype que contiene el metodo main para ejecutar el
 * ejercicio 1
 * 
 * @author Jose Cucanchon 20241020038
 * @author Luis Lopez 20241020045
 */
public class LauncherPatronPrototype {
    public static void main(String[] args) throws Exception {

        System.out.println("Ejercicio 1 - Patron Prototype\n");
        System.out.println("Creamos los animales base:");

        Animal leon = new Animal("Leo", "leon", "roar");
        leon.mostrarInformacion();
        Animal tigre = new Animal("Tigger", "tigre", "grr");
        tigre.mostrarInformacion();
        Animal mono = new Animal("Jorge", "mono", "ooh ooh aah aah");
        mono.mostrarInformacion();

        System.out.println("Ahora clonamos los animales base para hacer el resto del ejercicio:");

        Animal leon2 = (Animal) leon.clone();
        leon2.setNombre("mufasa");
        leon2.mostrarInformacion();

        Animal tigre2 = (Animal) tigre.clone();
        tigre2.setNombre("Falcao");
        tigre2.mostrarInformacion();

        Animal mono2 = (Animal) mono.clone();
        mono2.setNombre("Cesar");
        // aprovechamos para hacer una referencia a Planeta de los Simios :D
        mono2.setSonido("Mono solo... débil. Monos juntos... ¡fuertes!");
        mono2.mostrarInformacion();
    }
}
