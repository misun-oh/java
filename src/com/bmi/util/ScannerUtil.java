package com.bmi.util;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/*
스캐너를 이용해서 사용자로부터 입력된 값을 받아오는 유틸리티 객체
유틸리티 : 여러곳에서 공통으로 쓰는 기능을 static 메서드로 모아둔 도구 모음
*/
public class ScannerUtil {
  // getDouble 메서드에서 사용하기 위해서
  // 정적 멤버가 호출 하기 위해서는 정적 멤버 여야 함!!
  // 한글 깨짐을 방지하기 위해서 문카코드를 매개변수로 전달
  // private static Scanner s = new Scanner(System.in, StandardCharsets.UTF_8);
  private static Scanner s = new Scanner(System.in, "MS949");

  // 메세지를 출력하고 사용자로 부터 실수를 입력 받아서 반환 하는 메서드
  public static double getDouble(String msg){
    // 지역변수는 초기화 하지 않고 사용할 수 없다
    double d = 0.0;
    // 사용자의 입력을 대기하다가 값을 입력 받으면 double로 형변환후 반환
    while (true) {
      try {
        System.out.print(msg);
        d = s.nextDouble();
        // 남아있는 공백을 제거
        s.nextLine();
        break;
      } catch (Exception e) {
        System.out.println("숫자만 입력 가능 합니다.");
        // 기존의 남아 있는 엔터를 제거
        s.nextLine();
  
      }
      
    }
    return d;
    
  }


  public static void main(String[] args) {
    double height = ScannerUtil.getDouble("키(m)를 입력해주세요");

    System.out.println("키 : %s".formatted(height));
  }


  // 문자열을 받아서 반환하는 메서드 만들기
  // 코드를 자동으로 만드는 경우, 매개변수 이름이 타입으로 들어감... String string
  public static String getString(String msg) {
    System.out.print(msg);
    return s.nextLine();
  }


  
}
