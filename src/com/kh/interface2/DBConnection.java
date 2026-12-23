package com.kh.interface2;

public interface DBConnection {
  // 상수 - 대문자로 정의
  // public static final 생략가능
  int DEFAULT_TIMEOUT = 30;
  // 추상 메서드
  public void connect();
  public void executeQuery(String sql);
  public void disconnect();
}
