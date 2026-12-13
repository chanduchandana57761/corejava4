import java.util.Scanner;

public class StringPermutations {
    private static void generate(char[] letters, int index, StringBuilder output) {
        if (index == letters.length) {
            if (output.length() > 0) output.append(", ");
            output.append(letters);
            return;
        }

        for (int i = index; i < letters.length; i++) {
            swap(letters, index, i);
            generate(letters, index + 1, output);
            swap(letters, index, i);
        }
    }

    private static void swap(char[] letters, int a, int b) {
        char temp = letters[a];
        letters[a] = letters[b];
        letters[b] = temp;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char[] letters = input.nextLine().toCharArray();
        StringBuilder output = new StringBuilder();
        generate(letters, 0, output);
        System.out.println(output);
    }
}
