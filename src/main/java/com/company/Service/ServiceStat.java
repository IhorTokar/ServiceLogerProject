package com.company.Service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ServiceStat {
    @NotBlank
    private String serviceName;
    @NotBlank
    private String ipAddress;
    @NotNull
    private Integer port;
    @NotBlank
    private String state;
    @NotNull
    private LocalDateTime timeStamp;
}
