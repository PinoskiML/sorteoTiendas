public class Main {

    public static void main(String[] args) {
        System.out.println("Howdy!? This is sorteo de tiendas! \n");


        //  instance

        Papeleria papeleria = new Papeleria();
        TiendaInformatica tiendaInformatica = new TiendaInformatica();

        // fill up

        papeleria.inscribirDatos("Jimmy J Jackson Jr", "514-666-0987");
        papeleria.inscribirDatos("Jack Johnson", "514-666-9876");
        papeleria.inscribirDatos("John Jackson", "514-666-8765");

        System.out.println(" ");
        tiendaInformatica.inscribirDatos("Jimmy J Jackson Jr", "514-666-0987");
        tiendaInformatica.inscribirDatos("Jack Johnson", "514-666-9876");
        tiendaInformatica.inscribirDatos("John Jackson", "514-666-8765");




        //tiendaInformatica.instanceInformaticaClients();

        //  check winners

        System.out.println(" ");
        papeleria.comunicarResultado();
        tiendaInformatica.comunicarResultado();


    }
}
