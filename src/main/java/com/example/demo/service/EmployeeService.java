package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.GlobalException.ResourceNotFoundException;
import com.example.demo.Repository.DepartmentRepository;
import com.example.demo.Repository.EmployeeRepository;
import com.example.demo.Repository.ProjectRepository;
import com.example.demo.dto.EmployeeDTO;
import com.example.demo.dto.ProjectDTO;
import com.example.demo.entity.Department;
import com.example.demo.entity.Employee;
import com.example.demo.entity.Project;
import com.example.demo.mapping.EmployeeMapper;
import com.example.demo.mapping.ProjectMapper;

@Service
public class EmployeeService {
	private static final Logger logger =LoggerFactory.getLogger(EmployeeService.class);
	private final EmployeeRepository erepository;
	private final ProjectRepository prepository;
	private final EmployeeMapper mapper;
	private final ProjectMapper projectMapper;
	private final DepartmentRepository departmentRepository; 
	
	public EmployeeService(EmployeeRepository erepository, ProjectRepository prepository,
			EmployeeMapper mapper,ProjectMapper projectMapper,DepartmentRepository departmentRepository ) {
		this.erepository = erepository;
		this.prepository= prepository;
		this.mapper=mapper;
		this.projectMapper=projectMapper;
		this.departmentRepository =departmentRepository;
	}
	
	//Paging and sorting
	public Page<EmployeeDTO> getEmployees(int page, int size, String sortBy,String direction){
		Sort sort =direction.equalsIgnoreCase("desc")? Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
		Pageable pageable = PageRequest.of(page, size, sort);
		
		return erepository.findAll(pageable).map(mapper::toDTO);
	}
	
	//Fetching all Employee details
	public List<EmployeeDTO> getAllEmployees(){
		logger.info("Fetching all Employee Details");
		return erepository.findAll()
				.stream()
				.map(mapper::toDTO).toList();
	}
	
	//Fetching employee detail using ID
	public EmployeeDTO getEmployeeId(Long id){
		logger.info("Fetching Employee Detail By ID: " + id);
		Employee employee =erepository.findById(id).orElseThrow(
				() -> new ResourceNotFoundException("Employee not found with id :" + id));
		
		return mapper.toDTO(employee);
	}
	
	//Saving the Employee
	public EmployeeDTO SaveEmployee(EmployeeDTO dto) {
		logger.info("saving Employee: {}", dto.getFirstName());
		Employee employee = mapper.toEntity(dto);
	
		if(dto.getDepartment() !=null) {
			Department department =departmentRepository.findById(dto.getDepartment().getId())
					.orElseThrow(() -> new ResourceNotFoundException("Department not found with id :" + dto.getDepartment().getId()));
			
			employee.setDepartment(department);
					
		}
		
		if(dto.getProjects() !=null) {
			List<Project> projects =dto.getProjects().stream()
					.map(p -> prepository.findById(p.getId())
							.orElseThrow(() -> 
							new ResourceNotFoundException("Project not found with id :" + p.getId())))
					.collect(Collectors.toList());;
			
			employee.setProjects(projects);
			
					
		}
		
		Employee SavedEmployee = erepository.save(employee);
		
		return mapper.toDTO(SavedEmployee);
	}
	
	//updating the Employee
	public EmployeeDTO updateEmployee(Long id, EmployeeDTO employee) {
		logger.info("updating the Employee: {},{}", id,employee.getFirstName());
		Employee existing = erepository.findById(id).orElseThrow(() ->new ResourceNotFoundException("Employee details not found with id :" + id));
		existing.setFirstName(employee.getFirstName());
		existing.setLastName(employee.getLastName());
		existing.setEmail(employee.getEmail());
		existing.setPhone(employee.getPhone());
		existing.setSalary(employee.getSalary());
		existing.setDesignation(employee.getDesignation());
		
		if(employee.getDepartment() !=null) {
			Department department =departmentRepository.findById(employee.getDepartment().getId())
					.orElseThrow(() -> new ResourceNotFoundException("Department not found with id :" + employee.getDepartment().getId()));
			
			existing.setDepartment(department);
					
		}
		
		if(existing.getProjects() !=null) {
			List<Project> projects =employee.getProjects().stream()
					.map(p -> prepository.findById(p.getId())
							.orElseThrow(() -> new ResourceNotFoundException("Project not found with id :"+ p.getId())))
					.collect(Collectors.toList());
			
			existing.setProjects(projects);
			
					
		}
		
		Employee updateEmployee = erepository.save(existing);
		
		return mapper.toDTO(updateEmployee);
	}
	
	//Deleting the Employee details
	public void deleteEmployee(Long id) {
		logger.info("delete employee by ID: " + id);
		erepository.deleteById(id);
	}
	
	public EmployeeDTO assignProjectToEmployee(Long empId, Long projectId) {
		logger.info("Assign Project TO Employee: {}, Project: {}", empId,projectId);
		Employee employee = erepository.findById(empId)
				.orElseThrow(()-> new ResourceNotFoundException("Employee not found"));
		Project project =prepository
				.findById(projectId).orElseThrow(()-> new ResourceNotFoundException("Project not found"));
		
		employee.getProjects().add(project);
		
		Employee updatedEmployee = erepository.save(employee);
		return mapper.toDTO(updatedEmployee);
	}
	
	public List<ProjectDTO> getProjectByEmployee(Long id){
		logger.info("Get Project By Employee: {}"+ id);
		Employee employee = erepository
				.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found"));
		return employee.getProjects()
				.stream()
				.map(projectMapper::toDTO)
				.toList();
	}
	
}
