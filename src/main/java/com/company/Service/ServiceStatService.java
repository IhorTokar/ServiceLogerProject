package com.company.Service;

import com.company.config.AppConfig;
import com.company.storage.ServiceStatStorage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service

public class ServiceStatService {

    private final RestTemplate restTemplate;
    private final ServiceStatStorage serviceStatStorage;

    public UUID addServiceStat (ServiceStat serviceStat){
        log.info("Adding service stat {}", serviceStat);
        confirmService(serviceStat);
        return serviceStatStorage.post(serviceStat);
    }

    public void confirmService (ServiceStat serviceStat){
        String url = "http://" +
                serviceStat.getIpAddress() +
                ":" +
                serviceStat.getPort() +
                "/service/status";
        try {
    ResponseEntity<ServiceStat> response = restTemplate.getForEntity(url, ServiceStat.class);

    ServiceStat currentStatus = response.getBody();

    if (currentStatus != null && "OK".equals(currentStatus.getState())) {
        serviceStat.setState("CONFIRMED");
    }
} catch (Exception e){
    log.warn("Cannot confirm service {}",
            serviceStat.getServiceName());

    serviceStat.setState("UNREACHABLE");
}}
}
