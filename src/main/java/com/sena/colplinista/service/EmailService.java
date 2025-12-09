package com.sena.colplinista.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void enviarCorreo(String para, String asunto, String mensaje) {

        try {
            SimpleMailMessage email = new SimpleMailMessage();
            email.setTo(para);
            email.setSubject(asunto);
            email.setText(mensaje);

            mailSender.send(email);

            System.out.println("📨 Correo enviado a: " + para);

        } catch (Exception e) {
            System.out.println("❌ ERROR enviando correo: " + e.getMessage());
        }
    }
}