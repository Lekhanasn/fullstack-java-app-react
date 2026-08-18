package com.example.fullstackapp.config;
import com.example.fullstackapp.model.Employee;
import com.example.fullstackapp.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class DataLoader {
  @Bean CommandLineRunner seedDatabase(EmployeeRepository repository){return args->{if(repository.count()==0){repository.save(new Employee(null,"Aarav Sharma","aarav@example.com","Engineering",65000));repository.save(new Employee(null,"Priya Nair","priya@example.com","Human Resources",55000));repository.save(new Employee(null,"Rahul Kumar","rahul@example.com","Finance",60000));}};}
}
