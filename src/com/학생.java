package com;

public class 학생 extends 사람{

  // 부모의 생성자를 호출 해야한다!
  public 학생(String 이름, int 학번) {
    // super 키워드 : 부모의 멤버에 접근할기 위해서 사용
    // super(이름); -> 기본생성자가 없는경우 생성자를 호출 해줘야 함!!!
    super(이름);
    this.학번 = 학번;
  }

  private int 학번;

  public int get학번() {
    return 학번;
  }

  public void set학번(int 학번) {
    this.학번 = 학번;
  }
  
  @Override
  public String toString() {
    // TODO Auto-generated method stub
    return "%s \t %d".formatted(get이름(), get학번());
  }
  public static void main(String[] args) {
    학생 미자 = new 학생("오미자", 12345678);
    // toString -> 주소@hashcode -> 메서드 재정의
    System.out.println(미자.toString());

    사람 사람1 = new 사람("홍길동");
    System.out.println(사람1);

    // 자동형변환 - 자식을 부모의 타입으로 변환
    사람 사람2 = 미자;
    // System.out.println(사람2.get학번()); // 부모 타입이 가지고 있는 필드와 메서드만 사용이 가능하다
    System.out.println(사람2.toString());

  }
}


