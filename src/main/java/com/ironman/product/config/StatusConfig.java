package com.ironman.product.config;

import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithDefault;

import java.util.List;

@ConfigMapping(prefix = "record-status")
public interface StatusConfig {

    @WithDefault("A")
    String enabled();

    @WithDefault("E")
    String disabled();

    List<StatusData> statuses();

    interface StatusData {
        String code();

        String name();
    }
}
