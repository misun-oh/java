package com.kh.game;

public class App {

  // 전직 (person -> tanker, ahcher)
  public static Person selectJob(Person p, String jobType){
    if("T".equalsIgnoreCase(jobType)){
      return new Tanke(p);
    } else if ("A".equalsIgnoreCase(jobType)){
      return new Archer(p);
    } else {
      System.out.println("직업을 잘못 선택 하셨습니다.");
      return p;
    }
  }


  public static void main(String[] args) {
    Person aa = new Person("미자");
    Person bb = new Person("미자");

    if(aa.equals(bb)){
      System.out.println("a와 b는 같습니다.");
    } else {
      System.out.println("a와 b는 다릅니다.");
    }


    // 캐릭터 생성하기
    Person m = new Person("마리오");
    m.printStatus();
    m.levelUp(10);
    m.printStatus();
    m.attack();

    Weapon w1 = new Weapon("나무막대기", 10, 10);
    m.equipWeapon(w1);
    m.unequipWeapon();
    m.printStatus();

    // 다형성
    m.equipWeapon(new Bow());
    m.attack();
    m.printStatus();


    // 부모메서드 오버라이딩
    m.attack();
    m = selectJob(m, "T");
    m.attack();
    m = selectJob(m, "A");
    m.attack();
    
    // 자식이 가지고 있는 필드나 메서드에 접근 하기 위해서는 형변환이 필요!!!!!
    if(m instanceof Archer){
      Archer a =  (Archer)m; 
      // 자식이 가지고 있는 메서드, 필드는 형변환 해야지만 사용이 가능하다!!!!
      a.windstorm();
    }
  }

}
