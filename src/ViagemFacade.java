import ClassesDominio.Cliente;
import ClassesDominio.Reserva;
import Service.*;

public class ViagemFacade {

    private final VooService vooService;
    private final HotelService hotelService;
    private final TransporteService transporteService;
    private final ComprovanteService comprovanteService;
    private final NotificacaoService notificacaoService;



    public ViagemFacade() {
        this.vooService = new VooService();
        this.hotelService = new HotelService();
        this.transporteService = new TransporteService();
        this.comprovanteService = new ComprovanteService();
        this.notificacaoService = new NotificacaoService();
    }

    public Reserva reservasViagem(Cliente cliente, String destino){

        vooService.reservarVoo(destino);
        hotelService.reservaHotel(destino);
        transporteService.reservarTransporte(destino);
        notificacaoService.enviarConfirmacao(cliente,comprovanteService.gerarComprovante(destino,"RES 237"));

        return new Reserva(destino,"RES 237");
    }
}
