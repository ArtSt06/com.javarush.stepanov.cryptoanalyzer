import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileManager {

    public String readFile(String filePath) {
        Path inputFile = Path.of(filePath);

        try {
            String text = Files.readString(inputFile);
            return text.toLowerCase();
        } catch (IOException e) {
            System.out.println(AppConstants.FILE_READ_ERROR);
        }

        return null;
    }

    public String writeFile(String text, String filePath) {
        Path outputFile = Path.of(filePath);
        String fileName = outputFile.getFileName().toString();

        try {
            Files.writeString(outputFile, text);
            return fileName;
        } catch (IOException e) {
            System.out.println(AppConstants.FILE_WRITE_ERROR);
        }

        return null;
    }

    public boolean checkFileValidity(String filePath) {
        Path file = Path.of(filePath);

        if (Files.isRegularFile(file)) {
            return true;
        }

        System.out.println(AppConstants.NO_SUCH_FILE);
        return false;
    }

    public String createFile(String filePath, String suffix) {
        int dotIndex = filePath.lastIndexOf('.');
        int dotOffset = 0;

        for (String fileSuffix : AppConstants.FILE_SUFFIXES) {
            if (filePath.contains(fileSuffix)) {
                dotOffset = dotIndex - filePath.indexOf(fileSuffix);
                break;
            }
        }

        String pathName = filePath.substring(0, dotIndex - dotOffset) + suffix + filePath.substring(dotIndex);

        if (suffix.contains(AppConstants.FILE_SUFFIXES[2])) {
            Path path = Path.of(pathName);
            String newDirectory = path.getParent().toString() + AppConstants.NEW_DIRECTORY_NAME;

            if (!Files.exists(Path.of(newDirectory))) {
                try {
                    Files.createDirectory(Path.of(newDirectory));
                } catch (IOException e) {
                    System.out.println(AppConstants.FILE_CREATE_ERROR);
                }
            }

            pathName = newDirectory + '\\' + path.getFileName();
        }

        File newFile = new File(pathName);

        try {
            newFile.createNewFile();
            return pathName;
        } catch (IOException e) {
            System.out.println(AppConstants.FILE_CREATE_ERROR);
        }

        return null;
    }
}
