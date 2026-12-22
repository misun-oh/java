package com;
import java.util.Random;

// 1. 부모 클래스: 사람 (Person)
class Person {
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

    // 다형성을 확인하기 위한 기본 공격 메서드 (자식 클래스에서 오버라이딩)
    public void attack() {
        System.out.println("👊 [" + name + "]의 기본 주먹 공격!");
    }

    public void printStatus() {
        String weaponName = (weapon != null) ? weapon.getName() : "맨손";
        System.out.printf("📊 [상태창] 이름: %s | 직업: %s | Lv.%d | HP: %d | MP: %d | 무기: %s%n",
                name, this.getClass().getSimpleName(), level, maxHp, maxMp, weaponName);
    }
}

// 2. 자식 클래스들: 탱커, 법사, 궁수 (Person 상속)
class Tanker extends Person {
    public Tanker(Person p) {
        super(p.name);
        this.level = p.level;
        // 탱커 기본 스탯 (HP 500, MP 100) + 랜덤(0~5)
        Random rand = new Random();
        this.maxHp = 500 + rand.nextInt(6); // nextInt(6)은 0~5 반환
        this.maxMp = 100 + rand.nextInt(6);
        System.out.println("🛡️ [" + name + "]이(가) '탱커'로 전직했습니다!");
    }

    @Override
    public void attack() {
        System.out.println("🛡️ [" + name + "]이(가) 방패로 강하게 내리칩니다!");
    }
}

class Mage extends Person {
    public Mage(Person p) {
        super(p.name);
        this.level = p.level;
        // 법사 기본 스탯 (HP 200, MP 500) + 랜덤(0~5)
        Random rand = new Random();
        this.maxHp = 200 + rand.nextInt(6);
        this.maxMp = 500 + rand.nextInt(6);
        System.out.println("🔮 [" + name + "]이(가) '법사'로 전직했습니다!");
    }

    @Override
    public void attack() {
        System.out.println("🔥 [" + name + "]이(가) 파이어볼을 시전합니다!");
    }
}

class Archer extends Person {
    public Archer(Person p) {
        super(p.name);
        this.level = p.level;
        // 궁수 기본 스탯 (HP 300, MP 300) + 랜덤(0~5)
        Random rand = new Random();
        this.maxHp = 300 + rand.nextInt(6);
        this.maxMp = 300 + rand.nextInt(6);
        System.out.println("🏹 [" + name + "]이(가) '궁수'로 전직했습니다!");
    }

    @Override
    public void attack() {
        System.out.println("🏹 [" + name + "]이(가) 정밀 사격을 합니다!");
    }
}

// 3. 무기 부모 클래스 및 자식 클래스 (다형성)
class Weapon {
    private String name;
    private int bonusHp;
    private int bonusMp;

    public Weapon(String name, int bonusHp, int bonusMp) {
        this.name = name;
        this.bonusHp = bonusHp;
        this.bonusMp = bonusMp;
    }

    public String getName() { return name; }
    public int getBonusHp() { return bonusHp; }
    public int getBonusMp() { return bonusMp; }
}

class Shield extends Weapon {
    public Shield() { super("강철 방패", 150, 20); }
}

class Staff extends Weapon {
    public Staff() { super("현자의 지팡이", 20, 200); }
}

class Bow extends Weapon {
    public Bow() { super("엘프의 활", 80, 80); }
}

// 4. 실행 및 전직 시스템 테스트
public class Main {
    // 레벨 10 이상일 때만 전직을 허용하는 팩토리 메서드 (다형성 반환)
    public static Person selectJob(Person person, String jobType) {
        if (person.level < 10) {
            System.out.println("⚠️ 전직 실패: 레벨 10 이상만 직업을 선택할 수 있습니다. (현재 Lv." + person.level + ")");
            return person; // 전직 불가 시 기존 사람 객체 그대로 반환
        }

        switch (jobType) {
            case "탱커": return new Tanker(person);
            case "법사": return new Mage(person);
            case "궁수": return new Archer(person);
            default:
                System.out.println("⚠️ 존재하지 않는 직업입니다.");
                return person;
        }
    }

    public static void main(String[] args) {
        // 1. 초보자(사람) 생성
        Person player1 = new Person("홍길동");
        player1.printStatus();

        // 2. 레벨 10 미만일 때 전직 시도 -> 실패
        player1 = selectJob(player1, "탱커");

        // 3. 레벨업 후 10 달성 및 전직 (다형성: Person 타입 변수에 Tanker 객체 대입)
        player1.levelUp(9); // Lv.10 달성
        player1 = selectJob(player1, "탱커");
        player1.printStatus();
        player1.attack(); // 오버라이딩된 탱커의 공격 실행

        System.out.println("--------------------------------------------------");

        // 4. 무기 장착 및 교체 테스트
        player1.equipWeapon(new Shield()); // 방패 장착 (HP +150, MP +20)
        player1.printStatus();

        player1.equipWeapon(new Staff());  // 지팡이로 교체 (방패 옵션 빠지고 지팡이 옵션 적용)
        player1.printStatus();
    }
}