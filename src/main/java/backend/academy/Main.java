package backend.academy;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Main {
    public static void main(String[] args) {
        UserInterface userInterface = new UserInterface(System.out, System.in);
        userInterface.start();
    }
}
