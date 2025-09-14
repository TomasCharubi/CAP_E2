package e2_cap2_java_vip;

public class Principal {

    public static void main(String[] args) {
        //Creamos un objeto instanciado a la clase persona.
        Persona objeto=new Persona();
        //Con los metodos Setter mandamos datos.
        objeto.setAltura(1.73);
        objeto.setEdad(20);
        objeto.setNombre("Tomas");
        //Una vez que mandamos esos valores, hay que mostrarlos.
        System.out.println("Nombre:" + objeto.getNombre());
        System.out.println("Edad:" + objeto.getEdad());
        System.out.println("Altura:" + objeto.getAltura());
        /*El metodo getter basicamente, devuelve los valores actuales
        desde la otra clase hacia esta.
        */
    }
}
