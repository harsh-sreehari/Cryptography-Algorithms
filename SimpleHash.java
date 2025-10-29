import java.util.Scanner;

public class SimpleHash {

  public static byte xorHash(byte[] data) {
    byte result = 0;
    for (byte b : data) {
      result ^= b;
    }
    return result;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Message: ");
    String msg = sc.nextLine();
    sc.close();

    byte[] bytes = msg.getBytes();
    byte hash = xorHash(bytes);

    System.out.println("XOR Hash(Decimal): " + (hash & 0xFF));
    System.out.println("XOR Hash(Hex) 0x: " + Integer.toHexString(hash & 0xFF));
  }
}
