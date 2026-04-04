//Operators - Enciphering Secret Messages for a Security System
import java.util.Scanner;

class Cipher {

    public char encipher(char ch, int key) {
        key = key % 26;   // handle large keys

        if (Character.isUpperCase(ch)) {
            return (char) ('A' + (ch - 'A' + key) % 26);
        } else {
            return (char) ('a' + (ch - 'a' + key) % 26);
        }
    }
}

public class h16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char ch = sc.next().charAt(0);
        int key = sc.nextInt();

        Cipher cipher = new Cipher();     // Object creation
        System.out.print(cipher.encipher(ch, key));
    }
}