package com.kh.game;

public class Person {
    protected String name;
    protected int level;
    protected int maxHp;
    protected int maxMp;
    protected Weapon weapon; // 무기를 장착하기 위한 필드 (객체 합성)

    public Person(String name) {
        this.name = name;
        this.level = 1;
        this.maxHp = 100;
        this.maxMp = 50;
    }

    // 레벨업 메서드
    public void levelUp(int amount) {
        this.level += amount;
        System.out.println("🎉 [" + name + "] 레벨이 " + level + "이(가) 되었습니다!");
    }

    // 무기 장착 및 교체 메서드 (다형성 활용: 모든 자식 무기 객체를 Weapon 타입 하나로 받음)
    public void equipWeapon(Weapon newWeapon) {
        // 기존에 무기를 끼고 있었다면 기존 옵션 제거
        if (this.weapon != null) {
            this.maxHp -= this.weapon.getBonusHp();
            this.maxMp -= this.weapon.getBonusMp();
            System.out.println("🔄 기존 무기 [" + this.weapon.getName() + "] 해제");
        }

        // 새 무기 장착 및 옵션 적용
        this.weapon = newWeapon;
        this.maxHp += newWeapon.getBonusHp();
        this.maxMp += newWeapon.getBonusMp();
        System.out.println("⚔️ [" + name + "]이(가) [" + newWeapon.getName() + "]을(를) 장착했습니다! "
                + "(HP +" + newWeapon.getBonusHp() + ", MP +" + newWeapon.getBonusMp() + ")");
    }

    // 무기 제거하기
    public void unequipWeapon(){
      if(weapon != null){
        maxHp = maxHp - weapon.getBonusHp();
        maxMp -= weapon.getBonusMp();
      }
      weapon = null;
      System.out.println("[%s]이(가) 무기를 제거 했습니다.(HP %d, MP %d)".formatted(name, maxHp, maxMp));
    }


    // 다형성을 확인하기 위한 기본 공격 메서드 (자식 클래스에서 오버라이딩)
    public void attack() {
        System.out.println("👊 [" + name + "]의 기본 주먹 공격!");
    }

    public void printStatus() {
        String weaponName = (weapon != null) ? weapon.getName() : "맨손";
        System.out.printf("📊 [상태창] 이름: %s | 직업: %s | Lv.%d | HP: %d | MP: %d | 무기: %s%n",
                name, this.getClass().getSimpleName(), level, maxHp, maxMp, weaponName);
    }

    @Override
    public boolean equals(Object obj) {
      // person의 name속성 값이 같으면 같다고 판단
      if(obj instanceof Person){
        // 강제형변환, 명시적 형변환
        Person p = (Person)obj;
        // Object를 받는 매개변수로 기본타입을 전달 하고 싶은경우
        return name.equals(1);
      }
      return false;
    }

    @Override
    public int hashCode() {
    
    return name.hashCode();
    }


}


class Tanke extends Person{

  public Tanke(Person p) {
    super(p.name);
    this.level = p.level;
    this.maxHp = 200 + (int)(Math.random()*10+1) + p.maxHp;
    this.maxMp = 300 + p.maxMp;
    System.out.println("[%s]가 '탱커'로 전직 했습니다.".formatted(name));
  }
  
  @Override
  public void attack() {
    System.out.println("[%s]가 방패로 강하게 내려칩니다.".formatted(name));
  }
}

class Archer extends Person{
  public Archer(Person p) {
    super(p.name);
    this.level = p.level;
    this.maxHp = 200 + (int)(Math.random()*10+1) + p.maxHp;
    this.maxMp = 300 + p.maxMp;
    System.out.println("[%s]가 '궁수'로 전직 했습니다.".formatted(name));
  }
  
  @Override
  public void attack() {
    System.out.println("[%s]가 정밀 사격 합니다.".formatted(name));
  }

  public void windstorm(){
    System.out.println("[%s]가 폭풍을 발생합니다.".formatted(name));
  }
}