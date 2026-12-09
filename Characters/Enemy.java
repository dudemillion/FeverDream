package Characters;

/**
 * A basic enemy. Attack is overridden by seperate enemies.
 */
abstract class Enemy {
    public int hp;

    /**
     * Creates a new enemy.
     * @param hp The enemy's hp.
     */
    public Enemy(int hp) {
        this.hp = hp;
    }

    /**
     * An abstract method for attacking. Override with other enemies.
     * @return The damage dealt.
     */
    public abstract int attack();
}