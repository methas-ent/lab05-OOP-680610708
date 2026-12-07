package Character;
import Accessory.Watch;

public class Conan_kung extends BaseCharacter implements Detective {
    private static final int BASE_DAMAGE = 10;  //** กำหนดเองได้

    public Conan_kung() {
        super(BASE_DAMAGE);
    }

    @Override
    public int getAttackDamage() {
        return calcTotalDamage(Watch.class);  // Watch ได้โบนัส x1.5
    }

    @Override
    public void detectiveAttack(Character target) {
        attack(target);  // ใช้ attack() จาก BaseCharacter ไม่เขียนซ้ำ
    }
}