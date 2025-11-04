package usco.edu.co.parcial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@ComponentScan(basePackages = {"usco.edu.co.parcial", "tablascreacion", "repositiorios", "datainitializer", "servicios", "controladores"})
@EnableJpaRepositories(basePackages = "repositiorios")
@EntityScan(basePackages = "tablascreacion")
public class ParcialApplication {

	public static void main(String[] args) {
		SpringApplication.run(ParcialApplication.class, args);
	}

}
