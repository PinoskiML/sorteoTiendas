import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Papeleria implements sorteoClientes {

    private  String name;
    private String phone;

    Map<String, String> papeleriaClients = new HashMap<>();


/*    public void instancePapeleriaClients(){
        papeleriaClients.put("Jimmy J Jackson Jr", "514-666-0987");
        papeleriaClients.put("Jack Johnson", "514-666-9876");
        papeleriaClients.put("John Jackson", "514-666-8765");

        System.out.println("debug, papeleria clients added");

    }*/








    @Override
    public void inscribirDatos(String name, String phone) {

        System.out.println("Papelería: Cliente inscrito: " + name);
    }

    @Override
    public void comunicarResultado(){
        int winningNumber = (int)(Math.random()*1000) +1 ;
        System.out.println("Papelería: El número ganador es: " +winningNumber );

    }


}
