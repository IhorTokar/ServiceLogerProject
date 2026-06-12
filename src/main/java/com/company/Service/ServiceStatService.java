package com.company.Service;

import com.company.storage.ServiceStatStorage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service

public class ServiceStatService {
    private final ServiceStatStorage serviceStatStorage;

    public UUID addServiceStat (ServiceStat serviceStat){
        log.info("Adding service stat {}", serviceStat);
        return serviceStatStorage.post(serviceStat);
    }
}
