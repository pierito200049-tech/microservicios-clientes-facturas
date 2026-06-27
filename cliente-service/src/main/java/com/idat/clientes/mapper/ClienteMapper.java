package com.idat.clientes.mapper;
import com.idat.clientes.dto.ClienteDTO; import com.idat.clientes.model.Cliente; import org.mapstruct.Mapper; import java.util.List;
@Mapper(componentModel="spring") public interface ClienteMapper { ClienteDTO toDTO(Cliente c); Cliente toEntity(ClienteDTO d); List<ClienteDTO> toDTOList(List<Cliente> clientes); }
