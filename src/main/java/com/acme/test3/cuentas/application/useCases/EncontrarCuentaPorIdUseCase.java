package com.acme.test3.cuentas.application.useCases;

import com.acme.test3.cuentas.domain.model.Cuenta;

public interface EncontrarCuentaPorIdUseCase {
    public Cuenta encontrarCuentaPorId(Integer id);
}
