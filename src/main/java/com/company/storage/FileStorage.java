package com.company.storage;

import com.company.MyStorage;
import org.springframework.stereotype.Component;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


public class FileStorage implements MyStorage<Object> {

    private static final String FILE_PATH = "storage.dat";
    private Map<UUID, Object> map;

    public FileStorage() {
        map = loadFromFile();
    }

    // --- читаємо файл при старті ---
    private Map<UUID, Object> loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return new HashMap<>();

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (Map<UUID, Object>) in.readObject();
        } catch (Exception e) {
            return new HashMap<>();
        }
    }

    // --- зберігаємо файл після кожної зміни ---
    private void saveToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            out.writeObject(map);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Object get(UUID id) {
        return map.get(id);
    }

    @Override
    public UUID post(Object obj) {
        UUID id = UUID.randomUUID();
        map.put(id, obj);
        saveToFile();
        return id;
    }

    @Override
    public boolean put(UUID id, Object obj) {
        if (!map.containsKey(id)) return false;
        map.put(id, obj.toString());
        saveToFile();
        return true;
    }

    @Override
    public Object delete(UUID id) {
        Object value = map.remove(id);
        saveToFile();
        return value;
    }
}