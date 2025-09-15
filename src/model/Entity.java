package model;

import java.util.List;

public class Entity {

    private ClassePersonaggio char_class;
    private String name;
    private boolean is_friendly;
    private double HP;
    private List<Attack> attacks;

    public Entity(String name, boolean is_friendly, double HP, List<Attack> attacks, ClassePersonaggio char_class) {
        this.name = name;
        this.is_friendly = is_friendly;
        this.HP = HP + char_class.getHP_bonus();
        for (Attack a : attacks) {
            this.attacks.add(a);
        }
        this.char_class = char_class;
    }
}
