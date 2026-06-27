package com.idat.clientes.mapper;

import com.idat.clientes.dto.ClienteDTO;
import com.idat.clientes.model.Cliente;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-26T21:49:31-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25 (Oracle Corporation)"
)
@Component
public class ClienteMapperImpl implements ClienteMapper {

    @Override
    public ClienteDTO toDTO(Cliente c) {
        if ( c == null ) {
            return null;
        }

        ClienteDTO clienteDTO = new ClienteDTO();

        clienteDTO.setId( c.getId() );
        clienteDTO.setNombre( c.getNombre() );
        clienteDTO.setCorreo( c.getCorreo() );
        clienteDTO.setTelefono( c.getTelefono() );

        return clienteDTO;
    }

    @Override
    public Cliente toEntity(ClienteDTO d) {
        if ( d == null ) {
            return null;
        }

        Cliente cliente = new Cliente();

        cliente.setId( d.getId() );
        cliente.setNombre( d.getNombre() );
        cliente.setCorreo( d.getCorreo() );
        cliente.setTelefono( d.getTelefono() );

        return cliente;
    }

    @Override
    public List<ClienteDTO> toDTOList(List<Cliente> clientes) {
        if ( clientes == null ) {
            return null;
        }

        List<ClienteDTO> list = new ArrayList<ClienteDTO>( clientes.size() );
        for ( Cliente cliente : clientes ) {
            list.add( toDTO( cliente ) );
        }

        return list;
    }
}
