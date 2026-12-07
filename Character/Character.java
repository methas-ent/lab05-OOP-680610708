package Character;
import Accessory.Accessory;

public interface Character {
    void attack(Character target);   // แก้: attrack/taget -> attack/target
    void healHp();                   // แก้: healHP -> healHp (ให้ตรงโจทย์)
    void equipAcc(Accessory acc);
    void unequipAcc(Accessory acc);
    int getHp();
    int getLevel();
    void levelUp();
    void takeDamage(int dmg);        //** ให้ attack ลด HP เป้าหมายได้
}

