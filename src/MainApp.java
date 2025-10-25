import java.util.Scanner;

public class MainApp {
    private static final Scanner console = new Scanner(System.in);
    private static final CaesarCipher cipher = new CaesarCipher();
    private static final FileManager fileManager = new FileManager();
    private static String inputFile;
    private static int offset;

    public static void main(String[] args) {
        int actionNumber;

        System.out.println(AppConstants.WELCOME);

        do {
            System.out.println(AppConstants.POSSIBLE_ACTIONS);

            try {
                actionNumber = Integer.parseInt(console.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(AppConstants.NOT_A_NUMBER);
                actionNumber = -1;
                continue;
            }

            switch (actionNumber) {
                case 1:
                    requestUserInput(actionNumber);
                    cipher.encryptOrDecryptFile(inputFile, offset, 'e');
                    break;

                case 2:
                    requestUserInput(actionNumber);
                    cipher.encryptOrDecryptFile(inputFile, offset, 'd');
                    break;

                case 3:
                    requestUserInput(actionNumber);
                    cipher.bruteForce(inputFile);
                    break;

                case 4:
                    System.out.println(AppConstants.EXIT_MESSAGE);
                    break;

                default:
                    System.out.println(AppConstants.WRONG_COMMAND);
            }
        } while (actionNumber != 4);

        console.close();
    }

    public static void requestUserInput(int mode) {
        switch (mode) {
            case 1:
                System.out.println(AppConstants.FILE_TO_ENCODE);
                break;

            case 2:
            case 3:
                System.out.println(AppConstants.FILE_TO_DECODE);
        }

        do {
            inputFile = console.nextLine();
        } while (!fileManager.checkFileValidity(inputFile));

        if (mode == 3) {
            return;
        }

        System.out.println(AppConstants.OFFSET_INPUT);

        do {
            try {
                offset = Integer.parseInt(console.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(AppConstants.NOT_A_NUMBER);
                continue;
            }

            if (offset <= 0) {
                System.out.println(AppConstants.INVALID_OFFSET);
            }
        } while (offset <= 0);
    }
}
