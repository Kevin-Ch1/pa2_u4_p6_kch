package ec.edu.uce.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    private CuentaBancariaService bancariaService;

    @Inject
    private MailSerivce mailSerivce;

    @Inject
    private AuditoriaService auditoriaService;

    public String realizarTransferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {
        
        System.out.println("Nombre hilo: " + Thread.currentThread().getName());
        System.out.println("ID: " + Thread.currentThread().threadId());

        long inicio = System.currentTimeMillis();

        BigDecimal saldoDestino = this.bancariaService.agregaMonto(cuentaDestino, monto);
        BigDecimal saldoOrigen = this.bancariaService.restaMonto(cuentaDestino, monto);
        
        this.mailSerivce.enviarMail("kevin@gmail.com", "asunto", "Hola");
        this.auditoriaService.guardar("Auditoria");

        String mensaje = "Se realizo con exito, \nSu saldo destino es " + saldoDestino + " \nSu saldo origen es: "
                + saldoOrigen;

        long fin = System.currentTimeMillis();
        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo demora: " + tiempoTranscurrido);

        return mensaje;
    }

    public String realizarTransferenciaReactiva(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {
        
        System.out.println("Nombre hilo: " + Thread.currentThread().getName());
        System.out.println("ID: " + Thread.currentThread().threadId());

        long inicio = System.currentTimeMillis();
        
        Uni<BigDecimal> saldoDestino = this.bancariaService.agregaMontoPromesa(cuentaDestino, monto);
        Uni<BigDecimal> saldoOrigen = this.bancariaService.restaMontoPromesa(cuentaDestino, monto);
        
        this.mailSerivce.enviarMail("kevin@gmail.com", "asunto", "Hola");
        this.auditoriaService.guardar("Auditoria");
    
        Uni.combine().all().unis(saldoDestino, saldoOrigen).asTuple().map(resultado -> {
            String mensaje = "Se realizo con exito, \nSu saldo destino es " + resultado.getItem1() + " \nSu saldo origen es: "
                + resultado.getItem2();
                System.out.println(mensaje);
            return mensaje;
        }).toString();


        long fin = System.currentTimeMillis();
        long tiempoTranscurrido = fin - inicio;
        System.out.println("Tiempo demora: " + tiempoTranscurrido);

        return "Finalizado";
    }

}
