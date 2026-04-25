package com.example.descuento;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@ControllerAdvice //esta anotacion le dice a spring que esta clase tendra toda la configuracion de errores
//para todos los cntroladores del proyecto
public class GlobalExceptionHandler {
    @ExceptionHandler(PrecioInvalidoException.class)//aqui se especifica que tipo de error se quiere atrapar
    //en este caso el precioinvalidoexception
    public ResponseEntity<String> manejarPrecioInvalido(PrecioInvalidoException ex){ //este es el metodo manejador de errores
        //el ResponseEntity es el que envia una respuesta http del error con texto y manejarPrecioInvalido es el nombre del metodo
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
        //este es el retorno manual el cual devuelve un mensaje extraido cn el getMessege, y el HttpStatus.BAD_REQUEST que es que el usuario envio datos incorrectos
    }

    //en este caso se maneja una excepcion para cuando se ingresa otra cosa que no es un numero valido, ya sea como un caracter
    //MethodArgumentTypeMismatchException ya es uan propiedad originaria de java spring boot
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<String> manejarErrorDeTipo(MethodArgumentTypeMismatchException ex){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("DISEÑO 400 - ERROR DE FORMATO: El valor '"+ex.getMessage()+"' debe ser un número.");
    }

    //Por este lado es un tipo de excepcion tambien del mismo spring que ya es enfocado a cualquier tipo de error
    //basicamente ya son excepciones para errores de nivel de servidor
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> manejarErroresGenerales(Exception ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("DISEÑO 500 - ERROR INTERNO: Algo salio mal.");
    }

}
