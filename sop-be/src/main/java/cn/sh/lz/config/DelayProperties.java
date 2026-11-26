package cn.sh.lz.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "api.delay")
@Getter
@Setter
public class DelayProperties {
    private boolean enabled = true;

    private long timeout = 1000;
}
