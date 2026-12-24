package com.kh.collections;

import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

public class SetEx01 {

  // 로또 번호 생성기 printLotto()
  public static void printLotto(){
    Set<Integer> lotto = new TreeSet<>();
    Random random = new Random();
    while (lotto.size() < 6) {
      int i = random.nextInt(45) + 1; // 0 ~ n미만의 수까지
      lotto.add(i);
    }

    System.out.println(lotto);
    
  }

  public static void main(String[] args) {
    // 정적메서드 
    SetEx01.printLotto();

    // Set : 중복을 제거 하여 정렬후 저장
    // p651
    Set<Integer> treeset = new TreeSet<>();
    treeset.add(1);
    treeset.add(11);
    treeset.add(5);
    treeset.add(50);
    treeset.add(3);
    treeset.add(1);
    treeset.add(1);

    System.out.println(treeset.size());
    System.out.println(treeset);

  }
}
