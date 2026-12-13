import java.util.Scanner;

public class CheckStringRotation {
    public static boolean isRotation(String first, String second) {
        if (first.length() != second.length()) return false;
        if (first.isEmpty()) return true;

        for (int start = 0; start < first.length(); start++) {
            boolean matches = true;
            for (int j = 0; j < second.length(); j++) {
                if (first.charAt((start + j) % first.length()) != second.charAt(j)) {
                    matches = false;
                    break;
                }
            }
            if (matches) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String first = input.nextLine();
        String second = input.nextLine();
        System.out.println(isRotation(first, second) ? "Rotation" : "Not Rotation");
    }
}
