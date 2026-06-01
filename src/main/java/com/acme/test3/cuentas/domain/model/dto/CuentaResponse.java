package com.acme.test3.cuentas.domain.model.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record CuentaResponse(
         UUID nroCuenta,
         String propietario,
         BigDecimal saldo
) {
}
