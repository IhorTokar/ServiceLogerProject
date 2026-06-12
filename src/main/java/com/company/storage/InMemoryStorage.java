package com.company.storage;

import com.company.MyStorage;
import com.company.Service.ServiceStat;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


public class InMemoryStorage implements MyStorage<Object> {

    private final Map<UUID, Object> map  = new HashMap<>();

    @Override
    public Object get (UUID id){
        return map.get(id);
    }

    @Override
    public UUID post(Object obj){
        UUID id = UUID.randomUUID();
        map.put(id, obj);
        return id;
    }

    @Override
    public boolean put(UUID id, Object obj){
        if(!map.containsKey(id)) return false;

        map.put(id, obj);
        return true;
    }

    @Override
    public Object delete(UUID id){
        return map.remove(id);
    }


}
