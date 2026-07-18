package ec.edu.uce.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaBancariaService {

    public BigDecimal agregaMonto(String numeroDeCuenta, BigDecimal monto){
        System.out.println("Nombre hilo: " + Thread.currentThread().getName());
        System.out.println("ID: " + Thread.currentThread().threadId());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        BigDecimal saldo = BigDecimal.valueOf(1000);
        saldo = saldo.add(monto);
        return saldo;
    }

    public BigDecimal restaMonto(String numeroDeCuenta, BigDecimal monto){
        System.out.println("Nombre hilo: " + Thread.currentThread().getName());
        System.out.println("ID: " + Thread.currentThread().threadId());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        BigDecimal saldo = BigDecimal.valueOf(2000);
        saldo = saldo.subtract(monto);
        return saldo;
    }

    // Promesa se devuelva ambas cosas, la promesa y el bigdecimal
    public Uni<BigDecimal> agregaMontoPromesa(String numeroDeCuenta, BigDecimal monto){
        return Uni.createFrom().item(this.agregaMonto(numeroDeCuenta, monto));
    }

    public Uni<BigDecimal> restaMontoPromesa(String numeroDeCuenta, BigDecimal monto){
        return Uni.createFrom().item(() -> {
            // Todo lo que se demora en ejecutar
            return this.restaMonto(numeroDeCuenta, monto);
        });
    }


}
