package Accessory;

public class Card extends BaseAccessory {
    private static final int BONUS_PER_LEVEL = 10;  //** กำหนดเองได้

    public Card() {
        super("Card");  // ส่งชื่อให้ BaseAccessory
    }

    @Override
    public int getBonusDamage() {
        return BONUS_PER_LEVEL * level;  // ยิ่งเลเวลสูง โบนัสยิ่งเยอะ ไม่แก้ HP ใคร
    }
}