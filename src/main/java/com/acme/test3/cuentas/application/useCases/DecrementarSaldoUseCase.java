package com.acme.test3.cuentas.application.useCases;

import java.math.BigDecimal;

public interface DecrementarSaldoUseCase {
    public String decrementarSaldo(Integer id, BigDecimal monto);
}
