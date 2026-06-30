package com.codingshuttle.lakhan2.module2introduction.controllers;


import com.codingshuttle.lakhan2.module2introduction.dto.EmployeeDTO;
import com.codingshuttle.lakhan2.module2introduction.entities.EmployeeEntity;
import com.codingshuttle.lakhan2.module2introduction.exceptions.ResourceNotFoundException;
import com.codingshuttle.lakhan2.module2introduction.repositories.EmployeeRepository;
import com.codingshuttle.lakhan2.module2introduction.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping(path= "employees")
public class EmployeeController {
//    @GetMapping(path = "/getSecretMessage")
//    public String getSuperSecretMessage(){
//        return  " secretMessage : dncjdfnueef" ;
//    }
    private final EmployeeService employeeService;
    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeService employeeService, EmployeeRepository employeeRepository) {
        this.employeeService = employeeService;
        this.employeeRepository = employeeRepository;
    }


    @GetMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable(name = "employeeId")  Long id){
        Optional<EmployeeDTO> employeeDTO = employeeService.getEmployeeById(id);
        return employeeDTO
                .map(employeeDTO1 ->ResponseEntity.ok(employeeDTO1))
                .orElseThrow(()->new ResourceNotFoundException("Employee not found with id: "+id));
    }



    @GetMapping()
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees(@RequestParam(required = false,name = "inputage")Integer age,
                                                @RequestParam(required = false) String name){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }
    @PostMapping()
    public ResponseEntity<EmployeeDTO> createNewEmployee(@RequestBody  @Valid EmployeeDTO inputEmployee){
        EmployeeDTO savedEmployee = employeeService.createNewEmployee(inputEmployee);
        return  new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }
    @PutMapping(path = "/{employeeId}")
    public ResponseEntity<EmployeeDTO> updateEmployeeById(@RequestBody @Valid EmployeeDTO employeeDTO, @PathVariable Long employeeId){
        return ResponseEntity.ok(employeeService.updateEmployeeId(employeeId,employeeDTO)) ;
    }

    @DeleteMapping(path = "/{employeeId}" )
    public ResponseEntity<Boolean>deleteEmployeeById(@PathVariable Long employeeId)  {

      boolean gotDeleted = employeeService.deleteEmployeeById(employeeId);
      if(gotDeleted) return  ResponseEntity.ok(true) ;
      return  ResponseEntity.notFound().build();

    }

    @PatchMapping(path = "/{employeeId}" )
    public ResponseEntity<EmployeeDTO>updatedPartialEmployeeById(@RequestBody Map<String,Object>updates,
                                                  @PathVariable Long employeeId){
    EmployeeDTO employeeDTO = employeeService.updatedPartialEmployeeById(employeeId,updates);
    if(employeeDTO == null) return ResponseEntity.notFound().build();
    return ResponseEntity.ok(employeeDTO);
    }

}
