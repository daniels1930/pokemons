package model;

public class Pokemon {
    private String nombre;
    private TipoPokemon type;
    private int nivel;
    private int ataque;
    private int salud;

    public Pokemon(String nombre, TipoPokemon type, int nivel, int ataque, int salud) {
        this.nombre = nombre;
        this.type = type;
        this.nivel = nivel;
        this.ataque = ataque;
        this.salud = salud;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoPokemon getType() {
        return type;
    }

    public void setType(TipoPokemon type) {
        this.type = type;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setSalud(int salud) {
        this.salud = salud;
    }

    public int getSalud() {
        return salud;
    }


}
