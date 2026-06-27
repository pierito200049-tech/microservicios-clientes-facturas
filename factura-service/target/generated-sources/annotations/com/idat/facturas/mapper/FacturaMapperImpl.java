package com.idat.facturas.mapper;

import com.idat.facturas.dto.FacturaDTO;
import com.idat.facturas.model.Factura;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-26T22:32:56-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 25 (Oracle Corporation)"
)
@Component
public class FacturaMapperImpl implements FacturaMapper {

    @Override
    public FacturaDTO toDTO(Factura f) {
        if ( f == null ) {
            return null;
        }

        FacturaDTO facturaDTO = new FacturaDTO();

        facturaDTO.setId( f.getId() );
        facturaDTO.setClienteId( f.getClienteId() );
        facturaDTO.setConcepto( f.getConcepto() );
        facturaDTO.setMonto( f.getMonto() );
        facturaDTO.setEstado( f.getEstado() );

        return facturaDTO;
    }

    @Override
    public Factura toEntity(FacturaDTO d) {
        if ( d == null ) {
            return null;
        }

        Factura factura = new Factura();

        factura.setId( d.getId() );
        factura.setClienteId( d.getClienteId() );
        factura.setConcepto( d.getConcepto() );
        factura.setMonto( d.getMonto() );
        factura.setEstado( d.getEstado() );

        return factura;
    }

    @Override
    public List<FacturaDTO> toDTOList(List<Factura> facturas) {
        if ( facturas == null ) {
            return null;
        }

        List<FacturaDTO> list = new ArrayList<FacturaDTO>( facturas.size() );
        for ( Factura factura : facturas ) {
            list.add( toDTO( factura ) );
        }

        return list;
    }
}
