package lk.sampath.cas_facility_paper;

import lk.sampath.cas_facility_paper.decryptor.EarlyDecryptListener;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@SpringBootApplication
public class CasFacilityPaperApplication {

	public static void main(String[] args) {
		new SpringApplicationBuilder(CasFacilityPaperApplication.class)
				.listeners(new EarlyDecryptListener())
				.run(args);
	}


}
