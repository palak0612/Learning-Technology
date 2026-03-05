package java_practice;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class trycatch {
  public static void main(String[] args) throws NumberFormatException, IOException {
    int num = 0;
    // BufferedReader br = null;

    // by creating the object in try itself the close statement is predefined. once try gets over this resourse will get over automatically
    try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
      // InputStreamReader in = new InputStreamReader(System.in);
      // br = new BufferedReader(new InputStreamReader(System.in));
      num = Integer.parseInt(br.readLine());
      System.out.println(num);
    }
    // finally {
    // br.close();
    // } in new java we decalre this code in try itself
  }
}
