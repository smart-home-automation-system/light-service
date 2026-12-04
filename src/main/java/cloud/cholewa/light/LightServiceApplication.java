package cloud.cholewa.light;

import cloud.cholewa.light.config.EatonProperties;
import cloud.cholewa.light.config.EmptyHouseProperties;
import cloud.cholewa.light.config.InternalServiceProperties;
import cloud.cholewa.light.config.LocationProperties;
import cloud.cholewa.light.config.MonitorProperties;
import cloud.cholewa.light.config.NotificationConnectionProperties;
import cloud.cholewa.light.config.OccupancyProperties;
import cloud.cholewa.light.config.RulesProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties({
    NotificationConnectionProperties.class,
    InternalServiceProperties.class,
    OccupancyProperties.class,
    EmptyHouseProperties.class,
    RulesProperties.class,
    LocationProperties.class,
    MonitorProperties.class,
    EatonProperties.class
})
public class LightServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(LightServiceApplication.class, args);
    }
}
