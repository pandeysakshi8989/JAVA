//Input & Output - ASCII Decoder Tool
import java.util.Scanner;

class ASCIIDecoder {
    
    public char getCharacter(int value) {
        return (char) value;
    }
}

public class h8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int value = sc.nextInt();

        ASCIIDecoder decoder = new ASCIIDecoder();   // Object creation
        System.out.print(decoder.getCharacter(value));
    }
}
