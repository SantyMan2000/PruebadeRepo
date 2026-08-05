package com.rg.be.application.interceptors;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.Arrays;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Archivo
@Interceptor
public class ArchivoInterceptor {


@AroundInvoke

public Object crear(InvocationContext context)throws Exception{


  File archivo = new File("mi_archivo.txt");

        try {

            if (archivo.createNewFile()) {
                System.out.println("Archivo creado: " + archivo.getName());
            } else {
                System.out.println("El archivo ya existe.");
            }

            Object[] argumentos = context.getParameters();

            PrintWriter escritor = new PrintWriter(archivo);

            escritor.println(context.getMethod().getName());
            escritor.println("Tiempo: " + LocalDateTime.now());
            escritor.println("Método: " + context.getMethod().getName());
            // Imprime los valores reales del array en lugar del hash de memoria
            escritor.println("Argumentos: " + Arrays.toString(argumentos));
            escritor.println("-----------------------------------------");
            escritor.close();

        } catch (IOException e) {
            System.out.println("Ocurrió un error al crear o escribir el archivo.");
            e.printStackTrace();
        }

        return context.proceed();
}}

