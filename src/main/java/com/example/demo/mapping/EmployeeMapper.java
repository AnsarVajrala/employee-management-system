package com.example.demo.mapping;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.demo.dto.DepartmentDTO;
import com.example.demo.dto.EmployeeDTO;
import com.example.demo.dto.ProjectDTO;
import com.example.demo.entity.Department;
import com.example.demo.entity.Employee;

@Component
public class EmployeeMapper {
	public EmployeeDTO toDTO(Employee employee) {
		if(employee == null) {
			return null;
		}
		
		EmployeeDTO dto =new EmployeeDTO();
		dto.setId(employee.getId());
		dto.setFirstName(employee.getFirstName());
		dto.setLastName(employee.getLastName());
		dto.setEmail(employee.getEmail());
		dto.setPhone(employee.getPhone());
		dto.setSalary(employee.getSalary());
		dto.setDesignation(employee.getDesignation());
		
		if(employee.getDepartment() !=null) {
			Department department= employee.getDepartment();
			dto.setDepartment(new DepartmentDTO(
					department.getId(),
					department.getDepartmentName()));
		}
		
		if(employee.getProjects() !=null) {
			List<ProjectDTO> projects =employee.getProjects().stream()
					.map(project -> new ProjectDTO(project.getId(),
							project.getProjectName(),
							project.getClientName(),
							project.getStartDate(),
							project.getEndDate(),
							project.getStatus())).collect(Collectors.toList());
			
			dto.setProjects(projects);
		}
		return dto;
	}
	
	public Employee toEntity(EmployeeDTO dto) {
		
		if(dto==null) {
			return null;
		}
		
		Employee employee = new Employee();
		employee.setId(dto.getId());
		employee.setFirstName(dto.getFirstName());
		employee.setLastName(dto.getLastName());
		employee.setEmail(dto.getEmail());
		employee.setPhone(dto.getPhone());
		employee.setSalary(dto.getSalary());
		employee.setDesignation(dto.getDesignation());
		
		return employee;
	}
}
