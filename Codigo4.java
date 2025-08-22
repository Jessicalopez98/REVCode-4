package com.generation;
import java.util.Scanner; //se importa Scanner
//El codigo 4 es utilizado para jugar piedra papel o tijera de acuerdo al input que ingresemos en consola.
//se realizo switch case para dar funcionalidad de acuerdo al juego de azar que todo mexicano conoce.
public class Codigo4 {
    public static void main(String[] args) {
        // se deja un solo Scanner para simplificar (antes había dos sin args)
        Scanner sc = new Scanner(System.in);

        // Entrada del jugador 1
        System.out.print("Turno del jugador 1 (introduzca piedra, papel o tijeras): ");
        String j1 = sc.nextLine().toLowerCase(); // FIX: paso a minúsculas para evitar problemas con mayúsculas

        // Entrada del jugador 2
        System.out.print("Turno del jugador 2 (introduzca piedra, papel o tijeras): ");
        String j2 = sc.nextLine().toLowerCase();

        // equals() para comparar Strings (== no funciona bien en Java para comparar textos)
        if (j1.equals(j2)) {
            System.out.println("Empate");
        } else {
            int g = 2; // variable para guardar ganador (por defecto jugador 2)

            // Se agregaron break en cada case para evitar que el switch caiga en otros casos
            // Cambié "tijera" por "tijeras" para que coincida con la entrada esperada y agregue or
            
            switch (j1) {
                case "piedra":
                    if (j2.equals("tijera")) ;{
                    	
                        g = 1;
                    }
                    break;// Se agregaron break en cada case para evitar que el switch caiga en otros casos
                case "papel":
                    if (j2.equals("piedra")) {
                        g = 1;
                    }
                    break;// Se agregaron break en cada case para evitar que el switch caiga en otros casos
                case "tijeras":
                    if (j2.equals("papel")) {
                        g = 1;
                    }
                    break;// Se agregaron break en cada case para evitar que el switch caiga en otros casos
                default:
                    System.out.println("Opción inválida de jugador 1.");
                    sc.close();
                    return; // salimos del programa si jugador 1 escribió algo mal
            }
            System.out.println("Gana el jugador " + g);
        }

        sc.close();
    }
    
    //se agrega String normalizar para que en caso de ingresar tijera (como valor anterior) sea valido 
    //como tijera y se sigua respetando el juego.
    private static String normalizar(String jugada) {
        if (jugada == null) return null;
        String j = jugada.toLowerCase().trim();
        if (j.equals("piedra"))  return "piedra";
        if (j.equals("papel"))   return "papel";
        // aceptar singular y plural
        if (j.equals("tijera") || j.equals("tijeras")) return "tijeras";
        return null; // inválido
    }

}