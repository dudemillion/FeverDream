package Characters;
abstract class Enemy {
    public int hp;

    public Enemy(int hp) {
        this.hp = hp;
    }

    public abstract int attack();
}
// Unused.