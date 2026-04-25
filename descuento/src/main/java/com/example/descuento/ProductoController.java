package com.example.descuento;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //Restcontroller dice que esta es la clase que manejara las url
@RequestMapping("/api/productos") //ResquesMapping dice que la la url local sera localhost:8080/api/productos
public class ProductoController {
    private final DescuentoService descuentoService; //CREAMOS UNA VARIABLE TIPO INTERFAZ CON PRIVATE FINAL YA QUE CUANDO SPRING NOS DE LA HERRAMIENTA YA NOQUERREMSO QUE ANDIR LA CAMBIE COMO BUENA PRACTICA DE SEGURIDAD.

    public ProductoController(DescuentoService descuentoService) {
        this.descuentoService = descuentoService;
    }

    @GetMapping("/precio/{valor}")// getmapping decide que se hace una vez se ingresa a la url en el navegador y valor el parametro de una variable
    public String obtenerPrecio(@PathVariable double valor){
        //aqui se pone en uso la herramienta que inyecto spring
        double resultado= descuentoService.aplicarDescuento(valor);
        return "El precio final con el descuento es de: " + resultado;
    }

    @GetMapping("/error500")
    public String provocarError500(){
        int resultado =10/0;
        return "el resultado es: "+resultado;
    }



}
