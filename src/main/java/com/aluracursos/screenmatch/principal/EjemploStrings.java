package com.aluracursos.screenmatch.principal;

import java.util.Arrays;
import java.util.List;

public class EjemploStrings {

    public void muestraEjemplo(){

        List<String> nombres = Arrays.asList("Brenda", "Luis", "Maria Fernanda", "Erick", "Genesis");

        nombres.stream()
                .sorted()
                .limit(2)
                .filter(n -> n.startsWith("B"))
                .map(n -> n.toUpperCase())
                .forEach(System.out::println);
    }

}
