import java.util.Scanner;
import java.util.Base64;
import java.security.*;

public class DSS {
  public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Message: ");
    String msg = sc.nextLine();
    sc.close();

    KeyPairGenerator kpg = KeyPairGenerator.getInstance("DSA");
    kpg.initialize(512);
    KeyPair kp = kpg.generateKeyPair();

    Signature signer = Signature.getInstance("SHA256withDSA");
    signer.initSign(kp.getPrivate());
    signer.update(msg.getBytes());
    byte[] sign = signer.sign();
    String signB64 = Base64.getEncoder().encodeToString(sign);

    Signature verifier = Signature.getInstance("SHA256withDSA");
    verifier.initVerify(kp.getPublic());
    verifier.update(msg.getBytes());

    boolean verify = verifier.verify(sign);
    System.out.println("Public Key: " + Base64.getEncoder().encodeToString(kp.getPublic().getEncoded()));
    System.out.println("Signature: " + signB64);
    System.out.println("Verification: " + verify);
  }
}
