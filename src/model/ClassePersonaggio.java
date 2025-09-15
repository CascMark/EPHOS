package model;

public class ClassePersonaggio {

    private String name;
    private double HP_bonus;

    public ClassePersonaggio(String name, double HP_bonus){
        this.name = name;
        this.HP_bonus = HP_bonus;
    }

    public double getHP_bonus(){return HP_bonus;}

    public String getName(){return name;}
}
