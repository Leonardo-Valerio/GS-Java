package br.com.globalsolution.globalsolutionjava;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = { // SUBSTITUA O @EntityScan ANTIGO POR ESTE BLOCO
    "br.com.globalsolution.globalsolutionjava.modules.auth.entities",
    "br.com.globalsolution.globalsolutionjava.modules.checkin.entities",
    "br.com.globalsolution.globalsolutionjava.modules.sensor.entities"
})
public class GlobalsolutionjavaApplication {

    public static void main(String[] args) {
        SpringApplication.run(GlobalsolutionjavaApplication.class, args);
    }

}