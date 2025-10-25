public interface AppConstants {
    String WELCOME = "Добро пожаловать!";
    String NOT_A_NUMBER = "Необходимо ввести число. Повторите ввод:";
    String WRONG_COMMAND = "Введен неверный номер команды. Повторите ввод:";
    String EXIT_MESSAGE = "Программа завершена.";
    String POSSIBLE_ACTIONS = """
            Выберите нужное действие:
                1. Зашифровать файл
                2. Расшифровать файл
                3. Расшифровать файл методом BruteForce
                4. Выйти из программы""";
    String FILE_TO_ENCODE = "Введите путь к файлу для зашифровки:";
    String FILE_TO_DECODE = "Введите путь к файлу для расшифровки:";
    String NO_SUCH_FILE = "Такого файла нет. Повторите ввод:";
    String FILE_READ_ERROR = "При чтении файла произошла ошибка.";
    String FILE_CREATE_ERROR = "При создании файла произошла ошибка.";
    String FILE_WRITE_SUCCESSFUL = "Данные записаны в файл с именем %s";
    String FILE_WRITE_ERROR = "При записи в файл произошла ошибка.";
    String OFFSET_INPUT = "Введите ключ шифра:";
    String INVALID_OFFSET = "Ключ для шифрования должен быть больше нуля. Повторите ввод:";
    String[] FILE_SUFFIXES = {"_encrypted", "_decrypted", "_bruteforced_offset_"};
    String NEW_DIRECTORY_NAME = "\\Decrypted_with_bruteforce";
    String BRUTE_FORCE_COMPLETED = String.format("Результаты работы метода Brute Force записаны в папку %s", NEW_DIRECTORY_NAME.substring(1));
}
