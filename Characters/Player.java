package Characters;
/**
 * The player. Stores their HP, name, and max HP.
 */
public class Player {
    private String name;
    private int HP;
    private int maxHP;

    /**
     * Creates a new player. HP and max HP are by default 100, and the name is chosen by the player.
     * @param name
     */
    public Player(String name) {
        this.name = name;
        HP = 100;
        maxHP = 100;
    }

    /**
     * Gets the current value of name.
     * @return The player's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the current value of HP.
     * @return The player's HP.
     */
    public int getHP() {
        return HP;
    }

    /**
     * Gets the current value of max HP.
     * @return The player's max HP.
     */
    public int getMaxHP() {
        return maxHP;
    }

    /**
     * Sets the player's name to a new value.
     * @param name The new value.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the player's HP to a new value.
     * @param HP The new value.
     */
    public void setHP(int HP) {
        this.HP = HP;
    }

    /**
     * Sets the player's max HP to a new value.
     * Validates that max HP does not get set below the player's current HP.
     * @param maxHP The new value.
     */
    public void setMaxHP(int maxHP) {
        if (maxHP < this.getHP()) {
            System.out.println("Cannot set max HP below player HP.");
        } else {
            this.maxHP = maxHP;
        }
    }

    /**
     * Heals the player. Sets to max HP if the heal causes the HP to go over max HP.
     * @param HP The HP to heal.
     */
    public void heal(int HP) {
        if (HP <= 0) {
            System.out.println("Cannot heal 0 or negative health.");
        } else if ((this.getHP() + HP) > this.getMaxHP()) {
            this.HP = this.getMaxHP();
        } else {
            this.HP = (this.getHP() + HP);
        }
    }

    /**
     * Damages the player. Sets to minimum HP if the damage causes HP to go below the minimum HP.
     * @param damage The damage to inflict.
     */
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
