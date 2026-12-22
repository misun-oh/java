package com.kh.practice2.model.vo;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@ToString(callSuper = true)
@NoArgsConstructor
public class Dog extends Animal{

   

  public Dog(String name, String kinds, int weight) {
    super(name, kinds);
    this.weight = weight;
  }

  // 상수
  public static final String PLACE = "애견카페";
  private int weight;

  // 부모의 미구현 메서드를 구현 하지 않으면 추상 클래스가 됩니다!
  @Override
  public void speak() {
    // +는 문자열의 연결에 사용됨
    System.out.println(super.toString() + " 몸무게는 " + weight + "kg 입니다.");
  }
  
  public static void main(String[] args) {
    // final :  수정이 불가능
    // 메서드 앞에 붙으면 메서드의 오버라이딩 금지
    // 필드 앞에 붙이면 수정이 불가능
    // 클래스 앞에 붙으면 상속이 불가능
    // Dog.PLACE = "강아지 카페";
    // PLACE = "강아지 카페";
    
  }

}
