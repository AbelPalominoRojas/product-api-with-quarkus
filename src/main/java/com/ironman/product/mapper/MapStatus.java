package com.ironman.product.mapper;

import com.ironman.product.config.StatusConfig;
import com.ironman.product.model.api.RecordStatusResponse;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@ApplicationScoped
public class MapStatus {
    private final StatusConfig statusConfig;

    public RecordStatusResponse mappingStatus(String status) {
        return statusConfig.statuses().stream()
                .filter(s -> s.code().equals(status))
                .findFirst()
                .map(s -> new RecordStatusResponse()
                        .code(s.code())
                        .name(s.name()))
                .orElse(null);
    }
}
