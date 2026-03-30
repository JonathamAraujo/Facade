import ClassesDominio.Cliente;
import ClassesDominio.Reserva;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ViagemFacade viagem=new ViagemFacade();

        Cliente cliente1= new Cliente("Jhow","jhow@email.com");

        viagem.reservasViagem(cliente1,"Chile");


    }
}