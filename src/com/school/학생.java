package com.school;

public class 학생 {

  
  // 필드, 전역변수
  private String 이름;
  private int 나이;
  private String 학과;
  private boolean 재학여부;
  private boolean 출석여부;
  
  // 생성자
  public 학생() {
  }
  
  public 학생(String 이름, int 나이, String 학과, boolean 재학여부, boolean 출석여부) {
    this.이름 = 이름;
    this.나이 = 나이;
    this.학과 = 학과;
    this.재학여부 = 재학여부;
    this.출석여부 = 출석여부;

  }

  // 메서드
  public String info(){
    return "%s %d %s 재학여부 : %b 출석여부 : %b".formatted(이름, 나이, 학과, 재학여부, 출석여부);
  }

  public void 입실(){
    // 출석여부를 true로 변경하고 "000님 입실하셨습니다. " 메세지 출력
    출석여부 = true;
    System.out.println(이름 + "님 입실 하셨습니다.");
  }

  public void 퇴실(){
    출석여부 = false;
    System.out.println(이름 + "님 퇴실 하셨습니다.");
  }
  
  // set, get 메서드
  public String get이름() {
    return 이름;
  }

  public void set이름(String 이름) {
    this.이름 = 이름;
  }

  public int get나이() {
    return 나이;
  }

  public void set나이(int 나이) {
    this.나이 = 나이;
  }

  public String get학과() {
    return 학과;
  }

  public void set학과(String 학과) {
    this.학과 = 학과;
  }

  public boolean is재학여부() {
    return 재학여부;
  }

  public void set재학여부(boolean 재학여부) {
    this.재학여부 = 재학여부;
  }

  public boolean is출석여부() {
    return 출석여부;
  }

  public void set출석여부(boolean 출석여부) {
    this.출석여부 = 출석여부;
  }
  
  
  
}

