package com.idat.clientes.repository;
import com.idat.clientes.model.Cliente; import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository extends JpaRepository<Cliente, Long> { }
