package com.example.fullstackapp.controller;
import com.example.fullstackapp.model.Employee;
import com.example.fullstackapp.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/employees") @CrossOrigin(origins="http://localhost:5173")
public class EmployeeController {
  private final EmployeeService service;
  public EmployeeController(EmployeeService service){this.service=service;}
  @GetMapping public List<Employee> getAll(){return service.getAll();}
  @GetMapping("/{id}") public Employee getById(@PathVariable Long id){return service.getById(id);}
  @PostMapping @ResponseStatus(HttpStatus.CREATED) public Employee create(@Valid @RequestBody Employee employee){return service.create(employee);}
  @PutMapping("/{id}") public Employee update(@PathVariable Long id,@Valid @RequestBody Employee employee){return service.update(id,employee);}
  @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
