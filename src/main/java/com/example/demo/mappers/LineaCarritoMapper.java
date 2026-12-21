package com.example.demo.mappers;

import com.example.demo.dto.LineaCarritoDto;
import com.example.demo.model.LineaCarrito;
import com.example.demo.model.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LineaCarritoMapper {

    @Mapping(target = "nombre", expression = "java(nombre(linea.getProducto()))")
    @Mapping(target = "precio", source = "producto.precio")
    @Mapping(target = "cantidad", source = "cantidad")
    @Mapping(target = "subtotal", expression = "java(linea.getProducto().getPrecio() * linea.getCantidad())")
    LineaCarritoDto toDto(LineaCarrito linea);

    List<LineaCarritoDto> toDtoList(List<LineaCarrito> lineas);

    default String nombre(Producto producto) {
        return ((producto.getNombre() == null ? "" : producto.getNombre())
                + " " + producto.getTipo() + " " + producto.getMarca()).strip();
    }
}
