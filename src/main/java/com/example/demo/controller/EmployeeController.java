package com.example.demo.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.dto.ProjectDTO;
import com.example.demo.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employee")
@CrossOrigin("*")
public class EmployeeController {
	private final EmployeeService service;
	public EmployeeController(EmployeeService service) {
		this.service =service;
	}
	
	@GetMapping("/page")
	public Page<EmployeeDTO> getEmployees(@RequestParam(defaultValue ="0") int page,
			@RequestParam(defaultValue ="5") int size,
			@RequestParam(defaultValue ="id") String sortBy,
			@RequestParam(defaultValue ="asc") String direction){
		return service.getEmployees(page, size, sortBy, direction);
	}
	
	@Operation(summary = "Get All Employees")
	@GetMapping
	public List<EmployeeDTO> getAllEmployees(){
		return service.getAllEmployees();
	}
	
	@Operation(summary = "Get Employee BY ID")
	@GetMapping("/{id}")
	public EmployeeDTO getEmployeeById(@PathVariable Long id) {
		return service.getEmployeeId(id);
	}
	
	@Operation(summary = "Create the Employee")
	@PostMapping
	public EmployeeDTO saveEmployee(@Valid @RequestBody EmployeeDTO employee) {
		return service.SaveEmployee(employee);
	}
	
	@Operation(summary = "Update the Employee")
	@PutMapping("/{id}")
	public EmployeeDTO updateEmployee(@PathVariable Long id, @RequestBody EmployeeDTO employee ) {
		return service.updateEmployee(id, employee);
	}
	
	@Operation(summary = "Delete the Employee BY ID")
	@DeleteMapping("/{id}")
	public String deleteEmployee(@PathVariable Long id) {
		service.deleteEmployee(id);
		return "Employee deleted successfully";
	}
	
	@Operation(summary = "Assign Project to Employee")
	@PostMapping("/{empId}/projects/{projId}")
	public EmployeeDTO assignProjectToEmployee(@PathVariable Long empId, @PathVariable Long projectId) {
		return service.assignProjectToEmployee(empId, projectId);
	}
	
	@Operation(summary = "Get Project By Employee")
	@GetMapping("/{id}/projects")
	public List<ProjectDTO> getProjectByEmployee(@PathVariable Long id){
		return service.getProjectByEmployee(id);
	}
}
