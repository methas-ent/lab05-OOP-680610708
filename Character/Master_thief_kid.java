package Character;
import Accessory.Card;

public class Master_thief_kid extends BaseCharacter implements Thief {
    private static final int BASE_DAMAGE = 10;  //** กำหนดเองได้

    public Master_thief_kid() {
        super(BASE_DAMAGE);
    }

    @Override
    public int getAttackDamage() {
        return calcTotalDamage(Card.class);  // Card ได้โบนัส x1.5
    }

    @Override
    public void thiefAttack(Character target) {
        attack(target);
    }
}