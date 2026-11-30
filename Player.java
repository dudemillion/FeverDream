public class Player {
    private String name;
    private int HP;
    private int maxHP;

    public Player(String name) {
        this.name = name;
        HP = 100;
        maxHP = 100;
    }

    public String getName() {
        return name;
    }

    public int getHP() {
        return HP;
    }

    public int getMaxHP() {
        return maxHP;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public void setMaxHP(int maxHP) {
        if (maxHP < this.getHP()) {
            System.out.println("Cannot set max HP below player HP.");
        } else {
            this.maxHP = maxHP;
        }
    }

    public void Heal(int HP) {
        if (HP <= 0) {
            System.out.println("Cannot heal 0 or negative health.");
        } else if ((this.getHP() + HP) > this.getMaxHP()) {
            this.HP = this.getMaxHP();
        } else {
            this.HP = (this.getHP() + HP);
        }
    }

    public void takeDamage(int damage) {
        if (damage <= 0) {
            System.out.println("Cannot deal 0 or negative damage.");
        } else if ((this.getHP() - damage) < -50) {
            this.HP = -50;
        } else {
            this.HP = (this.getHP() - damage);
        }
    }
}
