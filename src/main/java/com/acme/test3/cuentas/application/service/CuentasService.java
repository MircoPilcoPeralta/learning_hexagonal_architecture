package com.acme.test3.cuentas.application.service;

import com.acme.test3.cuentas.application.useCases.CrearCuentaUseCase;
import com.acme.test3.cuentas.application.useCases.DecrementarSaldoUseCase;
import com.acme.test3.cuentas.application.useCases.EncontrarCuentaPorIdUseCase;
import com.acme.test3.cuentas.application.useCases.IncrementarSaldoUseCase;
import com.acme.test3.cuentas.domain.model.Cuenta;
import com.acme.test3.cuentas.domain.model.ports.repository.CuentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class CuentasService implements CrearCuentaUseCase, DecrementarSaldoUseCase, EncontrarCuentaPorIdUseCase, IncrementarSaldoUseCase {

    private final CuentaRepository cuentaRepository;

    @Override
    public void crearCuenta(String propietario, UUID nroCuenta) {
        cuentaRepository.save(new Cuenta(null, nroCuenta, propietario, BigDecimal.ZERO));
    }

    @Override
    public Cuenta encontrarCuentaPorId(Integer id) {
        return cuentaRepository.findById(id);
    }


    @Override
    public String incrementarSaldo(Integer id, BigDecimal monto) {
        try {
            cuentaRepository.incrementarSaldo(id, monto);
            return "Saldo incrementado";
        }
        catch (Exception e) {
            return "Error al incrementar saldo";
        }
    }
    
    @Override
    public String decrementarSaldo(Integer id, BigDecimal monto) {
        try {
            cuentaRepository.decrementarSaldo(id, monto);
            return "Saldo reducido correctamente";
        }
        catch (Exception e) {
            return "Error al reducir el saldo";
        }
    }

}
