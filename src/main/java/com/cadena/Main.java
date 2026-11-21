package com.cadena;

import com.cadena.infrastructure.database.ConexionDB;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   SISTEMA DE GESTION DE PEDIDOS - RESTAURANTE   ");
        System.out.println("==================================================");
        System.out.println("Probando conexion a Base de Datos...");
        boolean conecto = ConexionDB.getInstancia().probarConexion();
        if (conecto) {
            System.out.println("-> [OK] Conexion exitosa a la Base de Datos.");
        } else {
            System.out.println("-> [AVISO] No se pudo conectar a la BD. Configura src/main/resources/db.properties.");
        }
    }
}
