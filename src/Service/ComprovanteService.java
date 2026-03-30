package Service;

import ClassesDominio.Reserva;

public class ComprovanteService {

    public Reserva gerarComprovante(String destino,String codigo){
        System.out.println("Comprovante gerado!");
        return new Reserva(destino,"RES 237");
    }
}
