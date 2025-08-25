package jbasedconfiguration;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AccountMain {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(BeanConfiguration.class);
		
		Account acnt = ctx.getBean("getAccount", Account.class);
		
		System.out.println("Account number: " + acnt.getAccno() + " and account holder name is " + acnt.getCustName() + " with balance of " + acnt.getBalance());;
	}
}
