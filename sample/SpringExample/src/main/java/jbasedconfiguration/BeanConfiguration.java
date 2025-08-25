package jbasedconfiguration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
	@Bean
	public Account getAccount() {
		Account acn = new Account();
		acn.setAccno(12345);
		acn.setCustName("Satyam Kumar");
		acn.setBalance(1000000);
		
		return acn;
	}
}
