//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class DataServiceTXT {
    private String filePath = "./data.txt";
    Map<String, String> dataMap = new HashMap();

    public DataServiceTXT() {
        try {
            File file = new File(this.filePath);
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }

            this.loadFromFile();
        } catch (IOException e) {
            System.err.println("Error initializing data file: " + e.getMessage());
        }

    }

    public void put(String key, String value) {
        this.dataMap.put(key, value);

        try {
            this.writeToFile();
        } catch (IOException e) {
            System.err.println("Error storing data: " + e.getMessage());
        }

    }

    public String get(String key) {
        return (String)this.dataMap.get(key);
    }

    private void loadFromFile() throws IOException {
        File file = new File(this.filePath);
        if (file.exists() && file.length() != 0L) {
            String line;
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                while((line = reader.readLine()) != null) {
                    line = line.trim();
                    if (!line.isEmpty()) {
                        String[] parts = line.split(";", 2);
                        if (parts.length == 2) {
                            this.dataMap.put(parts[0], parts[1]);
                        }
                    }
                }
            }

        }
    }

    private void writeToFile() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(this.filePath))) {
            for(Map.Entry<String, String> entry : this.dataMap.entrySet()) {
                String var10001 = (String)entry.getKey();
                writer.write(var10001 + ";" + (String)entry.getValue());
                writer.newLine();
            }
        }

    }

    public static void main(String[] args) {
        DataServiceTXT service = new DataServiceTXT();
        service.put("username", "password");
        service.put("usr1", "pwd1");
        System.out.println("Loaded username: " + service.get("username"));
        System.out.println("Loaded usr1: " + service.get("usr1"));
    }
}
