package com.acme.test3.cuentas.domain.model.dto;

import java.math.BigDecimal;

public record IncrementarSaldoRequest(Integer id, BigDecimal monto) {
}
