package com.acme.test3.cuentas.domain.model.ports.repository;

import com.acme.test3.cuentas.domain.model.Cuenta;

import java.math.BigDecimal;

public interface CuentaRepository {

    public void save(Cuenta cuenta);

    public Cuenta findById(Integer id);

    public void delete(Cuenta cuenta);

    public String incrementarSaldo(Integer id, BigDecimal monto);

    public String decrementarSaldo(Integer Id, BigDecimal monto);

    public Cuenta findByNroCuenta(String nroCuenta);
}
