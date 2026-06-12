package com.company.Controller;

import com.company.Service.ServiceStat;
import com.company.Service.ServiceStatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
public class ServiceStatController {

    private final ServiceStatService serviceStatService;

    @PostMapping("/service/stat")
    public UUID addServiceStat(
            @Valid @RequestBody ServiceStat serviceStat){
        return serviceStatService.addServiceStat(serviceStat);
    }

}
