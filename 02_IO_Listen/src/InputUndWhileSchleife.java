import java.util.Scanner;

public class InputUndWhileSchleife {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String userName = "";

        while (userName.isEmpty()) {
            System.out.println("Bitte gib deinen Namen ein:");
            userName = scanner.nextLine();
        }

        System.out.println("Willkommen, " + userName + "!");
        scanner.close();
    }
}
