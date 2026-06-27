package com.idat.facturas.mapper;
import com.idat.facturas.dto.FacturaDTO; import com.idat.facturas.model.Factura; import org.mapstruct.Mapper; import java.util.List;
@Mapper(componentModel="spring") public interface FacturaMapper { FacturaDTO toDTO(Factura f); Factura toEntity(FacturaDTO d); List<FacturaDTO> toDTOList(List<Factura> facturas); }
