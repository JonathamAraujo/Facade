package ClassesDominio;

public class Reserva {

    private final String destino;
    private final String codigo= "RES 237";


    public Reserva(String destino, String codigo) {
        this.destino = destino;
    }

    public String getDestino() {
        return destino;
    }
    public String getCodigo() {
        return codigo;
    }
}
