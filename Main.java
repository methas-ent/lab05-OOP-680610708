import Accessory.*;
import Character.*;
import Character.Character;  // กันชนกับ java.lang.Character

public class Main {
    public static void main(String[] args) {
        Conan_kung conan = new Conan_kung();
        Master_thief_kid kid = new Master_thief_kid();
        Watch watch = new Watch();
        Card card = new Card();

        // 1) สวมอุปกรณ์ที่ตรงประเภท
        conan.equipAcc(watch);
        kid.equipAcc(card);
        System.out.println("Conan damage: " + conan.getAttackDamage()); // 10 + 10*1.5 = 25
        System.out.println("Kid damage:   " + kid.getAttackDamage());   // 25

        // 2) โจมตีกัน
        conan.detectiveAttack(kid);
        System.out.println("Kid HP: " + kid.getHp());     // 75
        kid.thiefAttack(conan);
        System.out.println("Conan HP: " + conan.getHp()); // 75

        // 3) อัปเลเวลอุปกรณ์แล้วโจมตีอีกที
        watch.levelUpAccs();
        System.out.println("Conan damage after watch lv2: " + conan.getAttackDamage()); // 10 + 20*1.5 = 40
        conan.detectiveAttack(kid);
        System.out.println("Kid HP: " + kid.getHp());     // 35

        // 4) ฟื้นฟู HP และอัปเลเวลตัวละคร
        kid.healHp();
        kid.levelUp();
        System.out.println("Kid HP: " + kid.getHp() + ", level: " + kid.getLevel()); // 42, 2

        // 5) ลองแย่งอุปกรณ์ที่มีเจ้าของแล้ว (กฎ: 1 ชิ้น 1 เจ้าของ)
        kid.equipAcc(watch);
        System.out.println("Watch owner is still Conan? " + (watch.getOwner() == conan)); // true

        // 6) ถอดแล้วเปลี่ยนมือ
        conan.unequipAcc(watch);
        kid.equipAcc(watch);
        System.out.println("Kid damage with Card + Watch: " + kid.getAttackDamage()); // 10 + 15 + 20 = 45
    }
}