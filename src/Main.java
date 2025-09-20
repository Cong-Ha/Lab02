import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Input your name: ");
        String inputName = myScanner.next();
        System.out.print("Input your age: ");
        int inputAge = myScanner.nextInt();
        System.out.print("Input your hobby: ");
        String inputHobby = myScanner.next();

        User user = new User(inputName, inputAge);
        user.DisplayInfo(inputName, inputAge);
        user.DisplayInfo(inputName, inputAge, inputHobby);

        int retirement = 65;
        user.DisplayInfo(inputName, inputAge, inputHobby, retirement);
    }
}