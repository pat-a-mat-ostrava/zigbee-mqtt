package cz.rj.mqtt;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

/// [Moquette doc](https://moquette-io.github.io/moquette/documentation.html)
///
@SpringBootApplication
public class IoTApplication {
    void main(String[] args) {
        new SpringApplicationBuilder(IoTApplication.class).run(args);
    }
}
