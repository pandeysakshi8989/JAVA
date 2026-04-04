//Input & Output - Character Analysis Tool
import java.util.Scanner;

class CharacterAnalyzer {
    
    public int getAscii(char ch) {
        return (int) ch;
    }
}

public class h7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);

        CharacterAnalyzer analyzer = new CharacterAnalyzer();   // Object creation
        System.out.print(analyzer.getAscii(ch));                // Method call
    }
}

