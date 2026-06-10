package src.main.java;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import src.main.java.entity.TimeStampEntity;
import src.main.java.repository.ITimeStampRepo;

@SpringBootApplication
public class S16TimeStampsJpaRepository4Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext cac=SpringApplication.run(S16TimeStampsJpaRepository4Application.class, args);
		ITimeStampRepo it=cac.getBean(ITimeStampRepo.class);
		
		TimeStampEntity tse=new TimeStampEntity();
		tse.setTimeStampID(1);
		tse.setTimeStampName("This is first time testing for updated time stamps t");
		it.save(tse);
	}

}
