package com.example.descuento;

//SE HEREDA DE RUNTIMEEXCEPTION ya que oermite que el error vuele por ahi hasta que alguien lo tome
public class PrecioInvalidoException extends RuntimeException{
    public PrecioInvalidoException(String mensaje){//esto es el constructor que recepta el mensaje
        super(mensaje);//aqui se hace referencia a la clase padre de RuntimeException ya que le pasa el mensaje al mismo
    }
}
