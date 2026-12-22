package com.kh.inherit;

import com.bmi.util.ScannerUtil;

public class WhileEx {
  public static void main(String[] args) {
    
    while (true) {
      String res = ScannerUtil.getString("계속 하시겠습니까?");
      //if(!res.equals("Y") || !res.equals("y")){
      // 대소문자 구분 없이 비교
      if(!res.equalsIgnoreCase("y")){
        // 반복문 탈출
        break;
      }
    }





    String menu = """ 
    메뉴
    1. 도서등록
    2. 도서대여
    3. 도서반납
    9. 종료
    """;
    
    while (true) {
      System.out.println(menu);
      int selected = (int)ScannerUtil.getDouble("메뉴를 선택하세요");
      if(selected == 1){
        System.out.println("도서 등록을 선택 하셨습니다.");
      } else if(selected ==2){
        System.out.println("도서 대여을 선택 하셨습니다.");
      } else if (selected == 9){
        System.exit(0);
      } else {
        System.out.println("메뉴 확인후 다시 입력하세요.");
      }
      
      
    }





  }
}
