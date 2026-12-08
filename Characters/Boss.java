package Characters;

public class Boss extends Enemy {

    public Boss(int hp) {
        super(hp);
    }

    @Override
    public int attack() {
        int attack = (int)(10 + (6 * Math.random()));
        return attack;
    }

    public int getHP() {
        return hp;
    }
}
