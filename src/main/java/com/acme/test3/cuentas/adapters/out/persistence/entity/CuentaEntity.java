package com.acme.test3.cuentas.adapters.out.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "cuenta")
@Setter
@Getter
public class CuentaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String propietario;

    @Column(unique = true, name = "nro_cuenta")
    private UUID nroCuenta;

    private BigDecimal saldo;
}
