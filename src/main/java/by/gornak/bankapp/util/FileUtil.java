package by.gornak.bankapp.util;

import by.gornak.bankapp.model.Client;
import by.gornak.bankapp.model.Account;

import java.io.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public final class FileUtil {

    private FileUtil() {
    }

    public static List<Client> readClients(String path) {
        List<Client> list = new ArrayList<>();
        File file = new File(path);

        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(";");
                list.add(new Client(
                        Integer.parseInt(p[0]),
                        p[1],
                        p[2]
                ));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public static void writeClients(String path, List<Client> clients) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (Client c : clients) {
                bw.write(c.getId() + ";" + c.getLastName() + ";" + c.getPhone());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Account> readAccounts(String path) {
        List<Account> list = new ArrayList<>();
        File file = new File(path);

        if (!file.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(";");
                list.add(new Account(
                        Integer.parseInt(p[0]),
                        Integer.parseInt(p[1]),
                        new BigDecimal(p[2])
                ));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public static void writeAccounts(String path, List<Account> accounts) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (Account a : accounts) {
                bw.write(a.getId() + ";" + a.getClientId() + ";" + a.getBalance());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}