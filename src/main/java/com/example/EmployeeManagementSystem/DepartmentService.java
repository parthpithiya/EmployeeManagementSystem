package com.example.EmployeeManagementSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository ;

    public List<Department> getAllDepartments(){
        return departmentRepository.findAll();
    }
    public Optional<Department> getDepartmentById(Long id){
        return departmentRepository.findAllById(id);
    }
    public void saveDepartment(Department department){
        departmentRepository.save(department);
    }
    public void deleteDepartment(Long id){
        departmentRepository.deleteById(id);
    }
}
