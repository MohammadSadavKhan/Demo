package com.example.demo.controller;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.EmployeeDto;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/emp")
@Tag(name = "Employee API", description = "Operations related to employees")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping(value = "/save")
//	public ResponseEntity<Employee> saveEmployee(@Valid @RequestBody EmployeeDto employeeDto) {
	public ResponseEntity<Employee> saveEmployee(@RequestBody EmployeeDto employeeDto) {
System.out.println(employeeDto);		
		Employee employee = employeeService.saveEmployee(employeeDto);
		
		return new ResponseEntity<Employee>(employee, HttpStatus.CREATED);
	}
	
	@Operation(summary = "Get all users")
	@RequestMapping(value = "/list", method = RequestMethod.GET)
	public ResponseEntity<List<Employee>> list() {
		
		return new ResponseEntity<List<Employee>>(employeeService.getEemployees(), HttpStatus.OK);
	}
	
	@GetMapping(value = "/get/{id}")
	public ResponseEntity<Employee> get(@PathVariable(value = "id") Integer empId) {
		return new ResponseEntity<Employee>(employeeService.getEemployee(empId), HttpStatus.OK);
	}
	
	@GetMapping(value = "/demo")
	public String get(@RequestParam String name, @RequestParam int value) {
		return name +" : "+ value;
	}
	
	@DeleteMapping(value = "/delete/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable("id") Integer empId) {
		employeeService.deleteEmployeee(empId);
		return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
	}
	
	@PostMapping("/fetch-data")
    public ResponseEntity<String> fetchDataFromThirdParty(@RequestBody String requestBody) {
        // Create headers if required
        HttpHeaders headers = new HttpHeaders();
        // Set any required headers

        // Create a request entity with the request body and headers
        HttpEntity<String> requestEntity = new HttpEntity<>(requestBody, headers);

        // Create a RestTemplate instance
        RestTemplate restTemplate = new RestTemplate();

        // Make the HTTP POST request to the third-party API
        ResponseEntity<String> responseEntity = restTemplate.exchange("http://third-party-api-url", HttpMethod.POST, requestEntity, String.class);

        // Return the response from the third-party API
        return responseEntity;
    }
	
	@RequestMapping(value = "/test", method = RequestMethod.GET)
    public String getWithBody(HttpServletRequest request) throws IOException {
        String body = request.getReader()
                             .lines()
                             .collect(Collectors.joining(System.lineSeparator()));
        return "Body received: " + body;
    }
}