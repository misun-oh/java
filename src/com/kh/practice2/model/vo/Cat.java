package com.kh.practice2.model.vo;


import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class Cat extends Animal{

  public Cat(String name, String kinds, String location, String color) {
    super(name, kinds);
    this.location = location;
    this.color = color;
  }

  private String location;
  private String color;

  @Override
  public void speak() {
    System.out.println(super.toString()
         + "%s에 서식하며 색상은 %s입니다.".formatted(location, color));
  }

}
