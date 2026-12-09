package Characters;

/**
 * Boss class. Stronger than an enemy.
 */
public class Boss extends Enemy {

    /**
     * Creates a new boss, same attributes of an enemy.
     * @param hp The boss's hp.
     */
    public Boss(int hp) {
        super(hp);
    }

    /**    (non-Javadoc)
     * Defines how the boss attacks.
     * @see Characters.Enemy#attack()
     */
    @Override
    public int attack() {
        int attack = (int)(10 + (6 * Math.random()));
        return attack;
    }

    /**
     * Gets the boss's HP.
     * @return The boss's HP.
     */
    public int getHP() {
        return hp;
    }
}
