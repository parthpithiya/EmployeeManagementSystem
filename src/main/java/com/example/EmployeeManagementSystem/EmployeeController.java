package com.example.EmployeeManagementSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Controller
@RequestMapping("/")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public String getAllEmploees(Model model){
        List<Employee> employees = employeeService.getAllEmployees();
        model.addAttribute("employees",employees);
        return "employee-list";
    }

    @GetMapping("/add")
    public String addEmployeeForm(Model model){
        model.addAttribute("employee", new Employee());
        model.addAttribute("department",departmentService.getAllDepartments());
        return "employee-form";
    }

    @GetMapping("/edit/{id}")
    public String showEmployeeForm(@PathVariable Long id, Model model){
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        if(employee.isPresent()){
            model.addAttribute("employee",employee.get());
            model.addAttribute("department",departmentService.getAllDepartments());
            return "employee-form";
        }
        else{
            return "redirect:/employees";
        }
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee){
        employeeService.saveEmployee(employee);
        return "redirect:/";
    }

//    @DeleteMapping("/delete/{id}")
//    public String deleteEmployee(@PathVariable Long id){
//        employeeService.deleteEmployee(id);
//        return "redirect:/";
//    }
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "redirect:/";
    }
//    @GetMapping("/delete/{id}")
//    public String deleteEmployee(@PathVariable Long id, RedirectAttributes redirectAttributes) {
//        try {
//            employeeService.deleteEmployee(id);
//            redirectAttributes.addFlashAttribute("message", "Employee deleted successfully.");
//        } catch (NoSuchElementException e) {
//            redirectAttributes.addFlashAttribute("errorMessage", "Employee not found.");
//        } catch (Exception e) {
//            redirectAttributes.addFlashAttribute("errorMessage", "An error occurred while deleting the employee.");
//        }
//        return "redirect:/employees";
//    }


}
