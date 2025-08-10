package com.example.sqlcurd.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootseed.dto.UserDTO;
import com.example.springbootseed.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;
	
	@PostMapping
	public ResponseEntity<UserDTO> create(@RequestBody UserDTO userDTO) {
		return new ResponseEntity<UserDTO>(userService.create(userDTO), HttpStatus.CREATED);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<UserDTO> update(@PathVariable String id, @RequestBody UserDTO userDTO) {
		return new ResponseEntity<UserDTO>(userService.update(id, userDTO), HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<UserDTO>> findAll() {
		return new ResponseEntity<List<UserDTO>>(userService.findAll(), HttpStatus.OK);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<UserDTO> findById(@PathVariable String id) {
		return new ResponseEntity<UserDTO>(userService.findById(id), HttpStatus.OK);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<UserDTO> deleteById(@PathVariable String id) {
		System.out.println("Success deleted entry by id " + id);
		return new ResponseEntity<UserDTO>(userService.deleteById(id), HttpStatus.OK);
	}
	
}
