package com.kh.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kh.inherit.practice.Person;

public class MapEx04 {
  public static void main(String[] args) {
    // 3명의 사람을 만들고 리스트에 담기
    List<Person> list = new ArrayList<>();
    list.add(new Person("사원1", 0, 0, 0));
    list.add(new Person("사원2", 0, 0, 0));
    list.add(new Person("사원3", 0, 0, 0));

    System.out.println(list);

    // 리스트와 title을 담는 map을 만들기
    // 키의 타입 : 정수, 값의 타입 : ?
    String title = "회원목록";

    // Object(참조타입만 사용가능)
    Map<Integer, Object> map = new HashMap<>();
    map.put(1, list);
    map.put(2, title);

    System.out.println("1 : " + map.get(1));
    System.out.println("2 : " + map.get(2));


  }
}
