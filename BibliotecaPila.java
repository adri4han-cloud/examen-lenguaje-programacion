/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Estudiante
 */

import java.util.Scanner;
import java.util.Stack;

class Libro {
    String isbn, titulo;
    boolean disponible = true;
    Libro(String i, String t) { isbn = i; titulo = t; }
    @Override
    public String toString() {
        if (disponible) return isbn + " | " + titulo + " | DISPONIBLE";
        else return isbn + " | " + titulo + " | PRESTADO";
    }
}

public class BibliotecaPila {
    static Stack<Libro> pila = new Stack<>();
    static Stack<Libro> aux = new Stack<>();
    static Stack<String> deshacer = new Stack<>();

    static Libro buscar(String isbn) {
        Libro enc = null;
        while (!pila.isEmpty()) {
            Libro l = pila.pop();
            if (l.isbn.equals(isbn)) enc = l;
            aux.push(l);
        }
        while (!aux.isEmpty()) pila.push(aux.pop());
        return enc;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            pila.push(new Libro("001", "Effective Java"));
            pila.push(new Libro("002", "Clean Code"));
            pila.push(new Libro("003", "Design Patterns"));
            pila.push(new Libro("004", "Intro to Algorithms"));
            pila.push(new Libro("005", "Learning Java"));
            
            int op = -1;
            while (op != 0) {
                System.out.println("\n1.Ver 2.Buscar 3.Prestar 4.Deshacer 5.Reporte 0.Salir");
                System.out.print("Opcion: ");
                op = sc.nextInt(); sc.nextLine();
                if (op == 1) {
                    for (int i = 0; i < pila.size(); i++) System.out.println(pila.get(i));
                }
                if (op == 2) {
                    System.out.print("ISBN: ");
                    Libro l = buscar(sc.nextLine());
                    if (l == null) System.out.println("No encontrado");
                    else System.out.println(l);
                }
                if (op == 3) {
                    System.out.print("ISBN: ");
                    Libro l = buscar(sc.nextLine());
                    if (l != null && l.disponible) {
                        l.disponible = false;
                        deshacer.push(l.isbn);
                        System.out.println("Prestado: " + l.titulo);
                    } else System.out.println("No disponible");
                }
                if (op == 4) {
                    if (deshacer.isEmpty()) System.out.println("Nada que deshacer");
                    else {
                        Libro l = buscar(deshacer.pop());
                        l.disponible = true;
                        System.out.println("Deshecho: " + l.titulo);
                    }
                }
                if (op == 5) {
                    for (int i = 0; i < pila.size(); i++) System.out.println(pila.get(i));
                }
            }
        }
    }
}
 