package com.company.storage;

import com.company.MyStorage;
import com.company.Service.ServiceStat;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
public class ServiceStatStorage  implements MyStorage<ServiceStat> {

    private final Map<UUID, ServiceStat> serviceStatMap = new HashMap<>();


    @Override
    public ServiceStat get(UUID id){
        return serviceStatMap.get(id);
    }

    @Override
    public UUID post(ServiceStat obj){
        UUID id = UUID.randomUUID();
        serviceStatMap.put(id, obj);
        return id;
    }

    @Override
    public boolean put(UUID id, ServiceStat obj){
        if(!serviceStatMap.containsKey(id))
            return false;

        serviceStatMap.put(id, obj);
        return true;
    }

    @Override
    public ServiceStat delete(UUID id){
        return serviceStatMap.remove(id);
    }
}
