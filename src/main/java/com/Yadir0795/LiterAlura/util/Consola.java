package com.Yadir0795.LiterAlura.util;

import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class Consola {

    private final Scanner scanner = new Scanner(System.in);

    public String leer(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    public int leerEntero(String mensaje) {
        System.out.print(mensaje);
        return Integer.parseInt(scanner.nextLine());
    }

    public void cerrar() {
        scanner.close();
    }
}
