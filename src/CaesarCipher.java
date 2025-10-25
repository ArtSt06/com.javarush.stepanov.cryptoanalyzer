import java.util.ArrayList;
import java.util.Arrays;

public class CaesarCipher {
    private static final FileManager fileManager = new FileManager();

    private static final ArrayList<Character> ALPHABET = new ArrayList<>(Arrays.asList(
            'а', 'б', 'в', 'г', 'д', 'е', 'ё', 'ж', 'з', 'и', 'й', 'к', 'л', 'м', 'н', 'о', 'п', 'р', 'с', 'т', 'у',
            'ф', 'х', 'ц', 'ч', 'ш', 'щ', 'ъ', 'ы', 'ь', 'э', 'ю', 'я', '.', ',', '"', ':', '-', '!', '?', ' '
    ));

    private static final int ALPHABET_LENGTH = ALPHABET.size();

    private String encryptOrDecrypt(String text, int offset, char mode) {
        int realOffset = offset % ALPHABET_LENGTH;
        if (realOffset == 0) {
            return text;
        }

        StringBuilder changedText = new StringBuilder(text);

        for (int i = 0; i < changedText.length(); i++) {
            char symbol = changedText.charAt(i);

            if (!ALPHABET.contains(symbol)) {
                continue;
            }

            int symbolIndex = ALPHABET.indexOf(symbol);
            int changedSymbolIndex;
            switch (mode) {
                case 'e':
                    changedSymbolIndex = (symbolIndex + realOffset) % ALPHABET_LENGTH;
                    break;

                case 'd':
                    changedSymbolIndex = symbolIndex - realOffset < 0 ? ALPHABET_LENGTH - 1 + symbolIndex - realOffset : symbolIndex - realOffset;
                    break;

                default:
                    changedSymbolIndex = symbolIndex;
            }
            changedText.setCharAt(i, ALPHABET.get(changedSymbolIndex));
        }

        return changedText.toString();
    }

    public void encryptOrDecryptFile(String filePath, int offset, char mode) {
        String text = fileManager.readFile(filePath);

        String changedText;
        String newFile;

        switch (mode) {
            case 'e':
                changedText = encryptOrDecrypt(text, offset, 'e');
                newFile = fileManager.createFile(filePath, AppConstants.FILE_SUFFIXES[0]);
                break;

            case 'd':
                changedText = encryptOrDecrypt(text, offset, 'd');
                newFile = fileManager.createFile(filePath, AppConstants.FILE_SUFFIXES[1]);
                break;

            default:
                changedText = text;
                newFile = filePath;
        }

        String fileName = fileManager.writeFile(changedText, newFile);

        if (fileName != null) {
            System.out.println(String.format(AppConstants.FILE_WRITE_SUCCESSFUL, fileName));
        }
    }

    public void bruteForce(String filePath) {
        String text = fileManager.readFile(filePath);
        for (int i = 1; i < ALPHABET_LENGTH; i++) {
            String decryptedText = encryptOrDecrypt(text, i, 'd');
            String decryptedFile = fileManager.createFile(filePath, AppConstants.FILE_SUFFIXES[2] + i);

            fileManager.writeFile(decryptedText, decryptedFile);
        }
        System.out.println(AppConstants.BRUTE_FORCE_COMPLETED);
    }
}
