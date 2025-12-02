package org.example.Models;

import java.util.UUID;

public class AdministradorUsuario extends Usuario {

    // ATRIBUTOS
    private int nivelAcceso;

    // CONSTRUCTOR
    public AdministradorUsuario(UUID id, String nombre, String email, String passwordHash, String rol, java.util.Date fechaRegistro, boolean estadoCuenta, int nivelAcceso) {
        super(id, nombre, email, passwordHash, rol, fechaRegistro, estadoCuenta);
        this.nivelAcceso = nivelAcceso;
    }
    // METODOS
    public void SuspenderUsuario(Usuario usuario) {
        if(usuario.estadoCuenta==false){
            System.out.println("El usuario ya está suspendido"
            );
        }else{
            usuario.estadoCuenta = false;
            System.out.println("El usuario ha sido suspendido");
        }
    }

    public void ReactivarUsuario(Usuario usuario) {
        // Lógica para reactivar un usuario
        if(usuario.estadoCuenta==true){
            System.out.println("El usuario ya está activo");
        }else{
            usuario.estadoCuenta = true;
            System.out.println("El usuario ha sido reactivado");
        }
    }

    // SETTER
    public void setNivelAcceso(int nivelAcceso) {
        while(nivelAcceso <1 || nivelAcceso >5){
            System.out.println("Nivel de acceso inválido. Debe estar entre 1 y 5.");
            return;
        }
        this.nivelAcceso = nivelAcceso;
    }
    public int getNivelAcceso() {
        return this.nivelAcceso;
    }
}