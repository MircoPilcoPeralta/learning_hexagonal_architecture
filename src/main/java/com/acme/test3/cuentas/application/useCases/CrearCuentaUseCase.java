package com.acme.test3.cuentas.application.useCases;

import java.math.BigDecimal;
import java.util.UUID;

public interface CrearCuentaUseCase {

    public void crearCuenta(String propietario, UUID nroCuenta);
}
