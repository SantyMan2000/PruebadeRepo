package com.rg.be.application.interceptors;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
public class MedirTiempoInterceptor {

    @AroundInvoke

    public Object medir(InvocationContext context) throws Exception {

        long inicio = System.currentTimeMillis();

        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();

        long total = fin - inicio;

        System.out.println("tiempo transucurrido :" + total + " ms");

        return resultado;

    }
}
