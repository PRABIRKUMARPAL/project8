import java.util.Scanner;

public class StringOperationsMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String    : ");
        String s1 = sc.nextLine();

        String changed = "";
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);

            if (ch >= 'a' && ch <= 'z')
                changed = changed + (char)(ch - 32);
            else if (ch >= 'A' && ch <= 'Z')
                changed = changed + (char)(ch + 32);
            else
                changed = changed + ch;
        }

        System.out.println("The string after changing the case is " + changed);

        String rev1 = "";
        for (int i = s1.length() - 1; i >= 0; i--) {
            rev1 = rev1 + s1.charAt(i);
        }

        System.out.println("The string after reversing is  " + rev1);

        String rev2 = new StringBuilder(s1).reverse().toString();

        System.out.println("The string after reversing using function is  " + rev2);

        System.out.print("\nEnter the second string for comparision : ");
        String s2 = sc.nextLine();

        int diff = s1.compareTo(s2);
        System.out.println("The difference between ASCII value is " + diff);

        System.out.print("\nEnter the string to be inserted into first string : ");
        String s3 = sc.nextLine();

        String inserted = s1 + " " + s3;
        System.out.println("The string after insertion is : " + inserted);

        System.out.print("\nEnter a String : ");
        String s4 = sc.nextLine();

        System.out.println("Uppercase: " + s4.toUpperCase());
        System.out.println("Lowercase: " + s4.toLowerCase());

        System.out.print("\nEnter a String : ");
        String s5 = sc.nextLine();

        System.out.print("Enter a character : ");
        char c = sc.next().charAt(0);
        sc.nextLine();

        int pos = s5.indexOf(c);

        if (pos == -1)
            System.out.println("Entered character is not present");
        else
            System.out.println("Position of entered character: " + pos);

        System.out.print("\nEnter a String : ");
        String s6 = sc.nextLine();

        String temp = s6.replaceAll("\\s+", "");
        String r = new StringBuilder(temp).reverse().toString();

        if (temp.equalsIgnoreCase(r))
            System.out.println("Entered string is palindrome");
        else
            System.out.println("Entered string is not a palindrome");

        System.out.print("\nEnter a String : ");
        String s7 = sc.nextLine();

        int words = 0;
        if (s7.trim().length() > 0)
            words = s7.trim().split("\\s+").length;

        int vowels = 0, consonants = 0;

        for (int i = 0; i < s7.length(); i++) {

            char ch = Character.toLowerCase(s7.charAt(i));

            if (ch >= 'a' && ch <= 'z') {

                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                    vowels++;
                else
                    consonants++;
            }
        }

        System.out.println("No. of words: " + words);
        System.out.println("No. of vowels: " + vowels);
        System.out.println("No. of consonants: " + consonants);
    }
}
