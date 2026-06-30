package com.codingshuttle.lakhan2.module2introduction.services;

import com.codingshuttle.lakhan2.module2introduction.dto.EmployeeDTO;
import com.codingshuttle.lakhan2.module2introduction.entities.EmployeeEntity;
import com.codingshuttle.lakhan2.module2introduction.exceptions.ResourceNotFoundException;
import com.codingshuttle.lakhan2.module2introduction.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;

import org.springframework.data.util.ReflectionUtils;

import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    private final ModelMapper modelMapper;


    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }



    public Optional<EmployeeDTO>getEmployeeById(long id){
//       Optional<EmployeeEntity> employeeEntity = employeeRepository.findById(id);
//       return  employeeEntity.map(employeeEntity1 -> modelMapper.map(employeeEntity, EmployeeDTO.class));
       return employeeRepository.findById(id).map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class));
    }

    public List<EmployeeDTO>  getAllEmployees(){
       List<EmployeeEntity>   employeeEntities  = employeeRepository.findAll();
       return employeeEntities
               .stream()
               .map(employeeEntity -> modelMapper.map(employeeEntity, EmployeeDTO.class))
               .collect(Collectors.toList());
    }

    public EmployeeDTO createNewEmployee(EmployeeDTO inputEmployee){
        EmployeeEntity toSaveEntity = modelMapper.map(inputEmployee, EmployeeEntity.class);
        EmployeeEntity savedEmployeeEntity =  employeeRepository.save(toSaveEntity);
        return modelMapper.map(savedEmployeeEntity, EmployeeDTO.class);
    }

    public EmployeeDTO updateEmployeeId(Long employeeId, EmployeeDTO employeeDTO) {
         isExistsByEmployeeId(employeeId);

        EmployeeEntity employeeEntity = modelMapper.map(employeeDTO, EmployeeEntity.class);
        employeeEntity.setId(employeeId);
        EmployeeEntity savedEmployeeEntity = employeeRepository.save(employeeEntity);
        return modelMapper.map(savedEmployeeEntity, EmployeeDTO.class);
    }
    public void isExistsByEmployeeId(Long employeeId){
        boolean exits = employeeRepository.existsById(employeeId);
        if(!exits) throw new ResourceNotFoundException("Employee not found with id: "+employeeId);

    }


    public boolean deleteEmployeeById(Long employeeId) {
       isExistsByEmployeeId(employeeId);

        employeeRepository.deleteById(employeeId);
        return true;
    }

    public EmployeeDTO updatedPartialEmployeeById(Long employeeId, Map<String, Object> updates) {
       isExistsByEmployeeId(employeeId);

        EmployeeEntity employeeEntity = employeeRepository.findById(employeeId).get();
        updates.forEach((field,value)->{
            Field fieldToBeUpdated = ReflectionUtils.getRequiredField(EmployeeEntity.class, field);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated,employeeEntity,value);
        });
        return modelMapper.map(employeeRepository.save(employeeEntity), EmployeeDTO.class);
    }
}
















