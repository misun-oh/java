package com.kh.inherit.practice;



import com.kh.interface1.Printable;
import com.kh.interface1.Saveable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


// 롬복라이브러리 - 보일러플레이트코드 (중복되는 코드 반복되는 코드)를 자동으로 만들어주는 라이브러리 
// 어노테이션을 이용해서 getter, setter 정의, toString메서드를 재정의 - 부모가 가진 메서드를 자식이 오버라이딩
// 어노테이션을 이용해서 기본 생성자, 매개변수 생성자를 정의 
// -> 라이브러리 추가및 확장프로그램 설치가 선행 되어야 한다!!!!!!
//    라이브러리는 /lib 폴더에 넣어야만 인식이 가능!!! -> Referenced Libraries에 추가되어야 함 
@Data // getter, setter, toString
//@Setter
//@Getter
//@ToString
@NoArgsConstructor // 기본생성자
@AllArgsConstructor // 매개변수 있는 생성자
// interface : 설계의 약속 - 추상메서드
// implements : interface에 구현체
// 만약 상속 이 있다면
public class Person implements Printable, Saveable{

  protected String name;
  private int age;
  private double height;
  private double weight;
  
  public Person(int age, double height, double weight) {
    
    this.age = age;
    this.height = height;
    this.weight = weight;
  }

  public String information(){
    return "%s \t %d \t %.2f \t %.2f".formatted(name, age, height, weight);  }

  @Override
  public void printInfo() {
    System.out.println(toString());
  }

  @Override
  public void save() {
    System.out.println(getName() + "님의 정보를 저장합니다.");
  }

 

    
}
