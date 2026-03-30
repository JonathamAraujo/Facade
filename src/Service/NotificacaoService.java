package Service;

import ClassesDominio.Cliente;
import ClassesDominio.Reserva;

public class NotificacaoService {

    public void enviarConfirmacao(Cliente cliente, Reserva reserva){
        System.out.printf("Confirmação enviada para: " + cliente.getNome() + " " + reserva.getCodigo());
    }
}
