package com.kh.inherit.practice;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

// extends : 부모를 지정
// 롬복어노테이션 클래스 선언부 상단에 작성
// @Data // setter, getter, toString
// @ToString(callSuper = true) // 부모의 필드를 포함해서 출력
// @Setter
// @Getter
// @ToString
@NoArgsConstructor // 기본생성자
@AllArgsConstructor // 매개변수 생성자
public class Employee extends Person{
  // 생성자
  public Employee(String name, int age, double height, double weight, int salary, String dept) {
    // 부모의 생성자
    // 생성자를 호출후 다른 코드들을 작성!
    super(age, height, weight); // 부모생성자를 호출
    super.name = name; // 부모 필드에 접근 (name 은 protected 접근제한자를 갖고 있으므로 상속 관계에서 접근이 가능)
    // super.age = 10; // private 으로 선언한 핃드는 접근 불가
    setAge(age); // -> setter 메서드를 이용해서 접근
    this.salary = salary;
    this.dept = dept;
  }
  // 급여
  private int salary;
  // 부서
  private String dept;

  @Override // 부모 메서드 재정의
  public String information() {
    return super.information() + "%d %s".formatted(salary, dept);
  }

  // @Override 부모의 메서드를 재정의 하는것을 의미 -> 부모가 가지고 있는 메서드와 동일한지 확인
  // -> 만약 메서드 선언부가 다르다면 컴파일 오류를 발생
  @Override
  public String toString() {
    return super.toString() + " salary=%d dept=%s".formatted(salary, dept);
  }

}
