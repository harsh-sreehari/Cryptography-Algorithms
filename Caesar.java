import java.util.Scanner;

public class Caesar {

  public static String encrypt(String msg, int shift) {
    String result = "";
    for (int i = 0; i < msg.length(); i++) {
      char ch = msg.charAt(i);
      if (Character.isLetter(ch)) {
        char base = Character.isUpperCase(ch) ? 'A' : 'a';
        ch = (char) (((ch - base + shift) % 26) + base);
      }
      result += ch;
    }
    System.out.println("Encrypted Message: " + result);
    return result;
  }

  public static void decrypt(String msg, int shift) {
    String result = "";
    for (int i = 0; i < msg.length(); i++) {
      char ch = msg.charAt(i);
      if (Character.isLetter(ch)) {
        char base = Character.isUpperCase(ch) ? 'A' : 'a';
        ch = (char) (((ch - base - shift) % 26) + base);
      }
      result += ch;
    }
    System.out.println("Decrypted Message: " + result);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Message: ");
    String msg = sc.nextLine();
    System.out.println("Enter Shift: ");
    int shift = sc.nextInt();
    sc.close();

    String enc = encrypt(msg, shift);
    decrypt(enc, shift);

  }
}
