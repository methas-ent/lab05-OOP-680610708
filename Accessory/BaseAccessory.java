package Accessory;
import Character.Character;

public abstract class BaseAccessory implements Accessory {
    protected String name ;
    protected int level;
    protected Character owner;
    private static final int START_LEVEL = 1;
//    int damage;
//    Accessory accs;

    public BaseAccessory(String name){
        this.name = name;
        this.level = START_LEVEL;
//        this.owner = owner; //(ซ้ำตัวเอง) owner เป็น null จนกว่าจะ equip
    }

    @Override
    public void levelUpAccs(){
        level++;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getLevel() {
        return level;
    }
    @Override
    public Character getOwner() {
        return owner;
    }

    @Override
    public void setOwner(Character owner) {
        this.owner = owner;
    }

    @Override
    public int getBonusDamage() {
        return 10 * level;
    }


//    public int getBonusDamage(){
//        if(owner === Conan_kung){
//            if(accs = watch){
//                return Detective.hp -= 0.3 * Conan_kung.hp;
//            } else {
//                return Detective.hp -= 0.1 * Conan_kung.hp;
//            }
//        }else { // owner == Master_thief_kid
//            if(accs = card){
//                return Conan_kung.hp -= 0.3 * Conan_kung.hp;
//            } else {
//                return Conan_kung.hp -= 0.1 * Conan_kung.hp;
//            }
//        }
//    }

    // แก้: ไม่เช็กชนิด owner/อุปกรณ์ใน method นี้ (=== และ = ใช้ผิด, และไปแก้ hp)
    // getBonusDamage() ให้ Card/Watch เขียนเองแค่ return ค่า ไม่แก้ HP ใคร


}