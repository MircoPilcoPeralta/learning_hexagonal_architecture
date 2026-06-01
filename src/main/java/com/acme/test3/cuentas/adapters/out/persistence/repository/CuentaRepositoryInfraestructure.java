package com.acme.test3.cuentas.adapters.out.persistence.repository;

import com.acme.test3.cuentas.adapters.out.persistence.entity.CuentaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CuentaRepositoryInfraestructure extends JpaRepository<CuentaEntity, Integer> {

    @Query("SELECT c FROM CuentaEntity c WHERE c.nroCuenta = :nroCuenta")
    public CuentaEntity encontrarPorNroDeCuentaQueryOptimizada(@Param("nroCuenta") String nroCuenta);
}
