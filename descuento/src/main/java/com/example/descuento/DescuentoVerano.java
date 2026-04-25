package com.example.descuento;

import org.springframework.stereotype.Service;

@Service
public class DescuentoVerano implements DescuentoService{
    @Override
    public double aplicarDescuento(double precio){
        if (precio <= 0){//analiza si el precio es menor a 0 para mandar la excepcion
            throw new PrecioInvalidoException("El precio: " + precio + ", es invalido. Debe ser mayor a 0");
            // con throw manda la excepcion de manera manual llamando a PrecioInvalidoException
        }
        return precio * 0.90;
    }
}


