package demo;

public class OperatorLogika {

  boolean a = true;
  boolean b = false;
  boolean c;

  public void demo() {

    // Konjungsi, AND
    c = a && b;
    System.out.println("true && false = " + c);

    // Disjungsi, OR
    c = a || b; 
    System.out.println("true || false = " + c);

    // Negasi, NOT
    System.out.println("!a = " + !a);

  }
}