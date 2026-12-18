package com.bmi;

import com.bmi.object.Bmi;

public class App {
  public static void main(String[] args) {
    Bmi bmi = new Bmi();

    while (true) {
      bmi.printHello();
      bmi.printBmi();
    }
  }
}
