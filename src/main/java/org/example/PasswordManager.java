package org.example;

import java.util.HashMap;
import java.util.Scanner;

public class PasswordManager {
    public void showMenu() {
        System.out.println("Gestor de contraseñas");
        System.out.println("1- Añadir contraseña");
        System.out.println("2- Borrar contraseña");
        System.out.println("3- Modificar contraseña");
        System.out.println("4- Mostrar contraseña");
        System.out.println("5- Salir");
        System.out.println("Elige una opción: ");
    }

    public static boolean doesThisUrlExists(HashMap<String, String> passwords, String url) {
        return passwords.containsKey(url);
    } // No usaría este metodo porque el programa hace lo mismo con el contains(key). Metodo DRY.


    public void addPassword(HashMap<String, String> passwords, String url, String password) {
        if(!doesThisUrlExists(passwords, url)) {
            passwords.put(url, password);
            System.out.println("Contraseña añadida exitosamente");
        }else  {
            System.out.println("Esta URL ya existe");;
        }
    }

    public void removePassword(HashMap<String, String> passwords, String url) {
        if (passwords.containsKey(url)) {
            passwords.remove(url);
            System.out.println("Contraseña eliminada correctamente");
        } else {
            System.out.println("No puedes eliminar una URL que no existe");
        }

    }

    public void modifyPassword(HashMap<String, String> passwords, String url, String password) {
        if (passwords.containsKey(url)) {
            passwords.put(url, password);
            System.out.println("Has modificado tu contraseña correctamente");
        } else {
            System.out.println("No puedes eliminar una URL que no existe");
        }

    }

    public void showPassword(HashMap<String, String> passwords, String url) {
        if (passwords.containsKey(url)) {
            System.out.println("La contraseña de " + url +" es  : " + passwords.get(url));
        }else{
            System.out.println("La url no existe");
        }
    }



}


