package lk.sampath.cas_facility_paper;

import lk.sampath.cas_facility_paper.decryptor.EarlyDecryptListener;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class CasFacilityPaperApplication {

	public static void main(String[] args) {
		new SpringApplicationBuilder(CasFacilityPaperApplication.class)
				.listeners(new EarlyDecryptListener())
				.run(args);
	}


}
