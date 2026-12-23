package com.kh.interface2;

public class App {
  public static void main(String[] args) {
    DBConnection dbc1 =  new Oracle();
    DBConnection dbc2 =  new MySql();
    DBConnection dbc3 =  new MariaDB();

    // 인터페이스의 구현체는 모두 동일한 메서드를 가지고 있다!!!
    // -> 사용방법이 똑같다.... -> 설계의 약속
    dbc1.connect();
    dbc2.connect();
    dbc3.connect();
  }
}
