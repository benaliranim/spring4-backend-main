package com.ranim.entities;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "nomVet", types = { Meuble.class })

public interface MeubleProjection {


		public String getNomMeuble();

}
