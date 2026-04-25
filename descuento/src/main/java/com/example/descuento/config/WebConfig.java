package com.example.descuento.config;

import com.example.descuento.interceptor.TiempoEjecucionInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final TiempoEjecucionInterceptor tiempoEjecucionInterceptor;

    //inyeccion del interceptor con metodo IoC
    public WebConfig(TiempoEjecucionInterceptor tiempoEjecucionInterceptor) {
        this.tiempoEjecucionInterceptor = tiempoEjecucionInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry){
        //se registra el interceptor para todas las rutas de api.
        registry.addInterceptor(tiempoEjecucionInterceptor).addPathPatterns("/api/**");
    }
}
