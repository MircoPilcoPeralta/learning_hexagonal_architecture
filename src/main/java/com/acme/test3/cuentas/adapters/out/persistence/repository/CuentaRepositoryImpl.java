package com.acme.test3.cuentas.adapters.out.persistence.repository;

import com.acme.test3.cuentas.adapters.out.persistence.entity.CuentaEntity;
import com.acme.test3.cuentas.domain.model.Cuenta;
import com.acme.test3.cuentas.domain.model.ports.repository.CuentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CuentaRepositoryImpl implements CuentaRepository
{

    private final CuentaRepositoryInfraestructure cuentaRepository;

    @Override
    public void save(Cuenta cuenta) {
        CuentaEntity cuentaEntity = new CuentaEntity();

        cuentaEntity.setNroCuenta(cuenta.getNroCuenta());
        cuentaEntity.setPropietario(cuenta.getPropietario());
        cuentaEntity.setSaldo(new BigDecimal(0));

        cuentaRepository.save(cuentaEntity);
    }

    public CuentaEntity update(Cuenta cuenta) {
        // realizo la conversion de cuenta a cuentaEntity, buscando el registro por id
        CuentaEntity cuentaEntity = cuentaRepository.findById(cuenta.getId())
                .orElseThrow(()-> new RuntimeException("Cuenta no encontrada"));

        return cuentaRepository.save(cuentaEntity);
    }

    @Override
    public Cuenta findById(Integer id) {
        Optional<CuentaEntity> cuentaEntityOptional = cuentaRepository.findById(id);

        return cuentaEntityOptional
                .map(cuentaEntity -> new Cuenta(cuentaEntity.getId(), cuentaEntity.getNroCuenta(), cuentaEntity.getPropietario(), cuentaEntity.getSaldo()))
                .orElse(null);

    }

    @Override
    public void delete(Cuenta cuenta) {

    }

    @Override
    public String incrementarSaldo(Integer id, BigDecimal monto) {
        // busco la cuenta por id
        Cuenta cuenta = findById(id);

        if (cuenta == null) {
            throw new RuntimeException("Cuenta no encontrada");
        }
        // incremento el saldo
        cuenta.setSaldo(cuenta.getSaldo().add(monto));

        update(cuenta);

        return "cuenta incrementada correctamente";
    }

    @Override
    public String decrementarSaldo(Integer Id, BigDecimal monto) {
        // busco la cuenta por id
        Cuenta cuenta = findById(Id);
        // verifico que la cuenta exista
        if (cuenta == null) {
            throw new RuntimeException("Cuenta no encontrada");
        }
        // verifico que el saldo sea mayor al monto a reducir
        if (cuenta.getSaldo().compareTo(monto) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }
        // resto el monto al saldo
        cuenta.setSaldo(cuenta.getSaldo().subtract(monto));
        update(cuenta);

        return "Saldo reducido correctamente";
    }

    @Override
    public Cuenta findByNroCuenta(String nroCuenta) {
        CuentaEntity cuentaEntity = cuentaRepository.encontrarPorNroDeCuentaQueryOptimizada(nroCuenta);
        return new Cuenta(cuentaEntity.getId(), cuentaEntity.getNroCuenta(), cuentaEntity.getPropietario(), cuentaEntity.getSaldo());
    }
}
