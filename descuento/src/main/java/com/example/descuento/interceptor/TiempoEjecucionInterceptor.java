package com.example.descuento.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class TiempoEjecucionInterceptor implements HandlerInterceptor {

    //Metodo antes que llegue la peticion al controlador
    //request que es el que contiene toda la informacion de la peticion http
    //response que es el que representa la respuesta http
    //handler es el que representa al controlador que mandara la peticion
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception{
        System.out.println("--- INTERCEPTOR: preHandle ---");
        //se obtiene el tiempo actual del sistema en milisegundos
        long tiempoInicio = System.currentTimeMillis();
        //guarda el tiempo request para compartirlo entre metodos del interceptor
        request.setAttribute("tiempoInicio", tiempoInicio);

        return true;//permite que la peticion continue hacia el controlador
    }


    //Metodo que se ejecuta luego de que el controlador procesa la peticion
    //* @param request         es el que tiene toda la informacion de la peticion http
     //* @param response       es el que respresenta la peticion http
     //* @param handler        es el que representa el controlador que mandara la peticion
     //* @param modelAndView   objeto que contiene datos y vista tipo MVC
     //* @throws               Es el que llama la excepcion en caso de error

    //* Lógica:
    //        * - Se usa principalmente para modificar la respuesta antes de enviarla
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response,
                           Object handler, ModelAndView modelAndView) throws Exception {
        System.out.println("--- INTERCEPTOR: postHandle (El controlador ya trabajó) ---");
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        //recuperando el timpo inicial del request
        long tiempoInicio = (long) request.getAttribute("tiempoInicio");
        //Obteniendo el tiempo del final de la duracion
        long timpoFinal = System.currentTimeMillis();
        //Obyeniendo el tiempo total de la peticion
        long duracion = timpoFinal - tiempoInicio;
        System.out.println("--- INTERCEPTOR: afterCompletion ---");

        //muestra de la URL consultada
        System.out.println("URL CONSULTADA: " + request.getRequestURI());
        //muestra el tiempo de la ejecucion en segundos
        System.out.println("Tiempo total de respuesta: " + duracion + "ms");
    }

}
