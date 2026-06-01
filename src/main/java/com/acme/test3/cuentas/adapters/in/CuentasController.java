package com.acme.test3.cuentas.adapters.in;

import com.acme.test3.cuentas.application.service.CuentasService;
import com.acme.test3.cuentas.domain.model.Cuenta;
import com.acme.test3.cuentas.domain.model.dto.CrearCuentaRequest;
import com.acme.test3.cuentas.domain.model.dto.CuentaResponse;
import com.acme.test3.cuentas.domain.model.dto.IncrementarSaldoRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cuentas")
@RequiredArgsConstructor
public class CuentasController {

    private final CuentasService cuentasService;

    @GetMapping("/{id}")
    public CuentaResponse obtenerCuentaPorId(@PathVariable("id") Integer id) {
        Cuenta cuenta = cuentasService.encontrarCuentaPorId(id);
        return new CuentaResponse(cuenta.getNroCuenta(), cuenta.getPropietario(), cuenta.getSaldo());
    }

    @PostMapping
    public void crearCuenta(@RequestBody CrearCuentaRequest crearCuentaRequest) {
        cuentasService.crearCuenta(crearCuentaRequest.propietario(), crearCuentaRequest.nroCuenta());
    }

    @PatchMapping("/incrementar")
    public String incrementarSaldo(@RequestBody IncrementarSaldoRequest incrementarSaldoRequest) {
        return cuentasService.incrementarSaldo(incrementarSaldoRequest.id(), incrementarSaldoRequest.monto());
    }

    @PatchMapping("/reducir")
    public String decrementarSaldo(@RequestBody IncrementarSaldoRequest incrementarSaldoRequest) {
        return cuentasService.decrementarSaldo(incrementarSaldoRequest.id(), incrementarSaldoRequest.monto());
    }

}
