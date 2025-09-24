package ui;

import java.util.Scanner;
import model.Controller;
import model.Pokemon;
import model.TipoPokemon;

public class Start {

    private Scanner sc;
    private Controller controller;

    public Start() {
        sc = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Start start = new Start();
        start.init();
    }

    public void init() {
        String ln = "asdafaff";

        Pokemon pika = new Pokemon("Pika", TipoPokemon.ELECTRICO, 213, 23, 1);

        System.out.println("Hola mundo, bienvenido a la aplicación de pokemon");

        System.out.println("Por favor ingresa el número de pokemons que deseas registrar: ");

        ln = sc.nextLine();

        int size = Integer.parseInt(ln);

        controller = new Controller(size);

        registerPokemons();

        showPokemons();

    }

    public void registerPokemons() {
        for (int i = 0; i < controller.getPokemons().length; i++) {
            System.out.println("Por favor ingresa el nombre del pokemon " + (i + 1));
            String name = sc.nextLine();

            System.out.println("Por favor ingrese el nivel del pokemon " + (i + 1));
            int nivel = sc.nextInt();
            sc.nextLine();

            System.out.println("Por favor ingrese el ataque del pokemon " + (i + 1));
            int ataque = sc.nextInt();
            sc.nextLine();

            System.out.println("Por favor ingrese la salud del pokemon " + (i + 1));
            int salud = sc.nextInt();
            sc.nextLine();

            System.out.println("Por favor ingresa el tipo del pokemon " + (i + 1));
            String type = sc.nextLine().trim().toUpperCase();

            TipoPokemon tipo = TipoPokemon.valueOf(type);

            controller.addPokemon(name, tipo, nivel, ataque, salud);

        }
    }

    public void showPokemons() {
        System.out.println("--------------------POKEMONES-------------------");
        for (int i = 0; i < controller.getPokemons().length; i++) {

            System.out.println("Pokemon # " + (i + 1));
            System.out.println("Nombre: " + controller.getPokemons()[i].getNombre());
            System.out.println("nivel: " + controller.getPokemons()[i].getNivel());
            System.out.println("Salud: " + controller.getPokemons()[i].getSalud());
            System.out.println("ataque: " + controller.getPokemons()[i].getAtaque());
            System.out.println("tipo: " + controller.getPokemons()[i].getType());
            System.out.println("---------------------------------------");
        }
    }

}