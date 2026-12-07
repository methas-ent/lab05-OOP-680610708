package Character;
import Accessory.Accessory;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseCharacter implements Character {
    protected int hp;
    protected int damage;
    protected int level;
    protected int mana;
    protected List<Accessory> accessories = new ArrayList<>(); //ใส่ได้หลายอัน


    private static final int MAX_HP = 100;
    private static final int LEVEL_START = 1;

    public BaseCharacter(int damage){
        this.hp = MAX_HP;
        this.level = LEVEL_START;
        this.damage = damage;
    }

    public abstract int getAttackDamage();  //** Conan/Kid เขียนเอง



    @Override
    public void attack(Character taget){
        taget.takeDamage(getAttackDamage());
    }

    @Override
    public void healHp(){
        hp = Math.min(MAX_HP , hp + (hp * 20/100)); // heal +20%
    }

    @Override
    public int getHp(){
        return hp;
    }

    @Override
    public void levelUp(){
        level++;
    }

    @Override
    public int getLevel(){
        return level;
    }

    @Override
    public void takeDamage(int dmg){
        hp = Math.max(0 , hp - dmg);
    }

    @Override
    public void equipAcc(Accessory acc){
        // อุปกรณ์ 1 ชิ้น มีเจ้าของได้แค่ 1 คน
        if(acc.getOwner() != null) return;
        accessories.add(acc);
        acc.setOwner(this);
    }

    @Override
    public void unequipAcc(Accessory acc){
        // ถ้าทิ้งของนชิ้นนั้น ให้ set ใหม่ เป็น null
        if(accessories.remove(acc)) acc.setOwner(null);
    }

    // รวมพลังโจมตี: โบนัสอุปกรณ์ตรงประเภท x1.5 (แทนที่ if-else ใน Accessory เดิม)
    protected int calcTotalDamage(Class<? extends Accessory> special) {
        int bonus = 0;
        for (Accessory a : accessories) {
            int b = a.getBonusDamage();
            bonus += special.isInstance(a) ? b * 3 / 2 : b;
        }
        return damage + bonus;
    }





}