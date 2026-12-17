package com.school;

public class App {
  public static void main(String[] args) {
    학생 학생1 = new 학생();
    학생1.set나이(33);
    학생1.set이름("아직자");
    학생1.set학과("사회체육학과");
    학생 학생2 = new 학생("오미자", 22, "컴퓨터공학", true, false);
    학생 학생3 = new 학생("이미자", 25, "경영학", true, false);

    System.out.println(학생1.info());
    System.out.println(학생2.info());
    System.out.println(학생3.info());
    
    학생3.입실();
    System.out.println(학생3.info());
    학생3.퇴실();
    System.out.println(학생3.info());
  }
}
