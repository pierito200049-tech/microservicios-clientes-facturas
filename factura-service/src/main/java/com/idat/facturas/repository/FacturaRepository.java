package com.idat.facturas.repository;
import com.idat.facturas.model.Factura; import org.springframework.data.jpa.repository.JpaRepository; public interface FacturaRepository extends JpaRepository<Factura, Long> { }
