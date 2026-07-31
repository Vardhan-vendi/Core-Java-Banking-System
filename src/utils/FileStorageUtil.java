package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;
import model.Account;

public class FileStorageUtil {
    private static final String FILE_NAME = "accounts.dat";

    public static void saveAccounts(Map<Long, Account> accounts) {
        try (
                FileOutputStream fos = new FileOutputStream(FILE_NAME);
                ObjectOutputStream oos = new ObjectOutputStream(fos);

        ) {
            oos.writeObject(accounts);
        } catch (IOException e) {

            e.printStackTrace();

        }

    }

    public static Map<Long, Account> loadAccounts() {
        File fs = new File(FILE_NAME);
        if (!fs.exists()) {
            return new HashMap<>();
        }
        try (FileInputStream fis = new FileInputStream(FILE_NAME);
                ObjectInputStream ois = new ObjectInputStream(fis);) {

            return (Map<Long, Account>) ois.readObject();

        } catch (IOException | ClassNotFoundException e) {
            // TODO: handle exception

            e.printStackTrace();
            return new HashMap<>();
        }

    }
}
