package com.kh.game;

/**
 * Weapon
 */
// 3. 무기 부모 클래스 및 자식 클래스 (다형성)
public class Weapon {
    private String name;
    private int bonusHp;
    private int bonusMp;

    // 기본생성자
    // public Weapon(){}
    public Weapon(String name, int bonusHp, int bonusMp) {
        this.name = name;
        this.bonusHp = bonusHp;
        this.bonusMp = bonusMp;
    }

    public String getName() { return name; }
    public int getBonusHp() { return bonusHp; }
    public int getBonusMp() { return bonusMp; }
}

// 다형성
// 상속 - 부모가 생성된후 자식이 생성
// 부모의 생성자가 호출 되어야함!!!
class Shield extends Weapon{
  public Shield() {
    super("나무방패", 100, 50);
  }
}

class Bow extends Weapon{
  public Bow() {
    super("엘프의 활", 70, 80);
  }
}