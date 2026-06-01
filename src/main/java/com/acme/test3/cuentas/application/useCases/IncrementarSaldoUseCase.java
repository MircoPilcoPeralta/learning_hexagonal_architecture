package com.acme.test3.cuentas.application.useCases;

import java.math.BigDecimal;

public interface IncrementarSaldoUseCase {
    public String incrementarSaldo(Integer id, BigDecimal monto);
}
