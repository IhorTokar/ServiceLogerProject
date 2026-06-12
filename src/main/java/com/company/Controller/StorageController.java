package com.company.Controller;

import com.company.MyStorage;
import com.company.api.StorageApi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class StorageController implements StorageApi {

    private final MyStorage storage;

    @Autowired
    public StorageController (MyStorage storage){
        this.storage = storage;
    }

    @Override
    public Object get(UUID id){
        return storage.get(id);
    }

    @Override
    public UUID post(Object obj){
        return storage.post(obj);
    }

    @Override
    public boolean put(UUID id, Object obj){
        return storage.put(id, obj);
    }

    @Override
    public Object delete(UUID id){
        return storage.delete(id);
    }
}
