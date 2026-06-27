package com.idat.facturas.client;
import com.idat.facturas.dto.ClienteDTO; import org.springframework.cloud.openfeign.FeignClient; import org.springframework.web.bind.annotation.*;
@FeignClient(name="cliente-service", url="${services.cliente.url}") public interface ClienteClient { @GetMapping("/api/clientes/{id}") ClienteDTO buscarCliente(@PathVariable("id") Long id); }
