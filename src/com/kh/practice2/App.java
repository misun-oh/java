package com.kh.practice2;

import com.kh.practice2.model.vo.Animal;
import com.kh.practice2.model.vo.Cat;
import com.kh.practice2.model.vo.Dog;

public class App {
  public static void main(String[] args) {
    // Animal 배열 
    Animal[] animalArr = new Animal[5];
    // 다형성
    animalArr[0] = new Dog("멍멍1", "말티즈", 10);
    animalArr[1] = new Dog("멍멍2", "보더콜리", 25);
    animalArr[2] = new Dog("댕댕이", "치와와", 8);
    animalArr[3] = new Cat("야옹이1", "페르시안 고양이", "경기도", "흰색");
    animalArr[4] = new Cat("야옹이2", "길고양이", "서울", "검정색");

    for(Animal a : animalArr){
      // 부모의 메서드를 재정의한 경우 
      // 부모타입으로 형변환 시에도 자식에서 재정의된 메서드가 실행되어지는것을 확인 할 수 있다
      a.speak();
    }
  }
}
