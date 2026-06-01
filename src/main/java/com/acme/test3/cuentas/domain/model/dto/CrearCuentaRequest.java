package com.acme.test3.cuentas.domain.model.dto;

import java.util.UUID;

public record CrearCuentaRequest(String propietario, UUID nroCuenta) {
}
