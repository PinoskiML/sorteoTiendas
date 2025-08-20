import java.util.HashMap;
import java.util.Map;

public class TiendaInformatica implements sorteoClientes {



    private  String name;
    private String phone;


    Map<String, String> informaticaClients = new HashMap<>();

    @Override
    public void inscribirDatos(String name, String phone) {
        this.name = name;
        this.phone = phone;
        System.out.println("Informática:  Cliente inscrito: " + name);
    }

    @Override
    public void comunicarResultado(){
        int winningNumber = (int)(Math.random()*1000) +1 ;
        System.out.println("Informática:  El número ganador es: " +winningNumber );

    }

/*    public void instanceInformaticaClients(){
        informaticaClients.put("Jimmy J Jackson Jr", "514-666-0987");
        informaticaClients.put("Jack Johnson", "514-666-9876");
        informaticaClients.put("John Jackson", "514-666-8765");


        System.out.println("debug, informatica clients added");

    }*/



}
