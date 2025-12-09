package com.sena.colplinista.service;

import com.stripe.Stripe;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class StripeService {

	@Value("${stripe.secret.key}")
	private String secretKey;

	@Value("${stripe.success.url}")
	private String successUrl;

	@Value("${stripe.cancel.url}")
	private String cancelUrl;

	/**
	 * Crear sesión de pago SOLO para el seguro estudiantil. Se envía el ID REAL de
	 * la matrícula dentro de metadata.
	 */
	public Session createCheckoutSessionSoloMatricula(Long amountCop, Integer idMatricula) throws Exception {

		Stripe.apiKey = secretKey;

		SessionCreateParams params = SessionCreateParams.builder().setMode(SessionCreateParams.Mode.PAYMENT)
				.addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)

				// ⭐ IMPORTANTE: guardar ID matrícula en metadata (Webhook lo recibirá)
				.putMetadata("idMatricula", idMatricula.toString())

				// PRODUCTO OBLIGATORIO
				.addLineItem(SessionCreateParams.LineItem.builder().setQuantity(1L)
						.setPriceData(SessionCreateParams.LineItem.PriceData.builder().setCurrency("cop")
								.setUnitAmount(amountCop)
								.setProductData(SessionCreateParams.LineItem.PriceData.ProductData.builder()
										.setName("Seguro Estudiantil")
										.setDescription("Pago obligatorio del seguro para la matrícula").build())
								.build())
						.build())

				// REDIRECCIONES DESPUÉS DEL PAGO
				.setSuccessUrl(successUrl + "?session_id={CHECKOUT_SESSION_ID}").setCancelUrl(cancelUrl)

				.build();

		return Session.create(params);
	}

	/**
	 * Obtener estado del pago desde Stripe
	 */
	public Session retrieveSessionStatus(String sessionId) throws Exception {
		Stripe.apiKey = secretKey;
		return Session.retrieve(sessionId);
	}
}
