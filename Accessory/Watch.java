package Accessory;

public class Watch extends BaseAccessory {
    private static final int BONUS_PER_LEVEL = 10;  //** กำหนดเองได้

    public Watch() {
        super("Watch");
    }

    @Override
    public int getBonusDamage() {
        return BONUS_PER_LEVEL * level;
    }
}