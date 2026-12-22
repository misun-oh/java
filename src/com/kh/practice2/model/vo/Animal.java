package com.kh.practice2.model.vo;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Data // getter, setter, toString 메서드 재정의 - 필드의 값을 출력
// 추상메서드를 하나라도 가지고 있으면 추상 클래스가 된다
// 생성 할 수 없다
public abstract class Animal {

  private String name;
  private String kinds;

  // abstract : 추상메서드를 만드는 키워드
  // 메서드인데 코드블럭{}이 없는 메서드
  // 자식에게 코드의 구현을 위임

  /*
    공통된 설계규격을 만들어 일관성을 보장
  */
  public abstract void speak();

  public static void main(String[] args) {
    // 추상클래스는 미완성 메서드를 포함하고 있으므로 생성할 수 없다!
    // new Animal();
  }
}
