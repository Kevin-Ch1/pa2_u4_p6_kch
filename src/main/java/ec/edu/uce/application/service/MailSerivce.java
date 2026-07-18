package ec.edu.uce.application.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailSerivce {

    public void enviarMail(String destino, String asunto, String cuerpo){
        System.out.println("Nombre hilo: " + Thread.currentThread().getName());
        System.out.println("ID: " + Thread.currentThread().threadId());
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Se envia un correo a " + destino);
    }

}
