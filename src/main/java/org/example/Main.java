package org.example;

import java.util.HashMap;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        HashMap<String,String> passwords = new HashMap<String,String>();
        PasswordManager passwordManager = new PasswordManager();

        int option;

        do {
            passwordManager.showMenu();
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1 -> {
                    System.out.println("Has elegido añadir contraseña");
                    System.out.println("Ahora introduce tu URL");
                    String addedUrl = sc.nextLine();
                    System.out.println("Introduce tu contraseña");
                    String addedPassword = sc.nextLine();
                    passwordManager.addPassword(passwords, addedUrl, addedPassword); //Le paso la firma del metodo
                }
                case 2 ->{
                    System.out.println("Has elegido borrar contraseña");
                    System.out.println("Introduce tu URL");
                    String addedUrl = sc.nextLine();
                    passwordManager.removePassword(passwords, addedUrl);
                }
                case 3 -> {
                    System.out.println("Has elegido modificar contraseña");
                    System.out.println("Introduce tu URL");
                    String addedUrl = sc.nextLine();
                    System.out.println("Introduce tu nueva contraseña");
                    String addedPassword = sc.nextLine();
                    passwordManager.modifyPassword(passwords, addedUrl, addedPassword);
                }
                case 4 -> {
                    System.out.println("Has elegido mostrar contraseña");
                    System.out.println("Introduce tu URL");
                    String addedUrl = sc.nextLine();
                    passwordManager.showPassword(passwords, addedUrl);
                }
                case 5 -> System.out.println("Salir");
                default -> System.out.println("Opción incorrecta");
            }
        } while (option != 5);

        sc.close();

    }
}
