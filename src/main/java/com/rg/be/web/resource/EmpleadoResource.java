package com.rg.be.web.resource;

import com.rg.be.application.service.EmpleadoService;

import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/empleado")
public class EmpleadoResource {

    @Inject
    private EmpleadoService eS;

    @Path("/guardarArchivos")
    @POST

    public void instertarTXT() throws Exception{

        this.eS.guardarTxt();
    }

@Path("/guardarArchivosP")
    @POST
     public void instertarTXTParalel() throws Exception{

        this.eS.guardarTxtParalelo();
    }

    @Path("/guardarReactivo")
    @POST
    public void InstertarReact ()throws Exception{

        this.eS.guardarTxtMulti();
    }

}
