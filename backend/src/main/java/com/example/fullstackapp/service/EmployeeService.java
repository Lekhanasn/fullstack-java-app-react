package com.example.fullstackapp.service;
import com.example.fullstackapp.model.Employee;
import com.example.fullstackapp.repository.EmployeeRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service
public class EmployeeService {
  private final EmployeeRepository repository;
  public EmployeeService(EmployeeRepository repository){this.repository=repository;}
  public List<Employee> getAll(){return repository.findAll();}
  public Employee getById(Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Employee not found"));}
  public Employee create(Employee employee){repository.findByEmail(employee.getEmail()).ifPresent(e->{throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already exists");});return repository.save(employee);}
  public Employee update(Long id,Employee incoming){Employee current=getById(id);repository.findByEmail(incoming.getEmail()).ifPresent(existing->{if(!existing.getId().equals(id)) throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already exists");});current.setName(incoming.getName());current.setEmail(incoming.getEmail());current.setDepartment(incoming.getDepartment());current.setSalary(incoming.getSalary());return repository.save(current);}
  public void delete(Long id){Employee e=getById(id);try{repository.delete(e);}catch(DataIntegrityViolationException ex){throw new ResponseStatusException(HttpStatus.CONFLICT,"Employee cannot be deleted",ex);}}
}
