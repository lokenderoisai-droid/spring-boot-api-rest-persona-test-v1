package com.persona.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

/*
 * API/MICROSERVICIOS
 * 
 * LE LLAMAN:  VERBOS O RECURSOS A LOS = GET,    PUT,   DELETE,  POST
 * 										SELECT, UPDATE, DELETE, INSERT
 * 
 * ENDPOINTS/RECURSOS 
 * 
 */

// ENLAZA EL PROYECTO BACK (API REST) CON EL PROYECTO FRONT
@CrossOrigin(origins = "http://localhost:4200", maxAge = 3600)
@RestController
@RequestMapping({"personas"})
public class PersonaController {

	@Autowired
	private IPersonaService service;
	
	// ENDPOIN, METHOD GET: http://localhost:7575/personas/listar
	@GetMapping("listar")
	public List<Persona> listarPersonas(){
		List<Persona> personas = (List<Persona>) service.listPersonas();
		return personas;
	}
	
	// ENDPOIN, METHOD GET: http://localhost:7575/personas/1
	@GetMapping("/{id}")
	public ResponseEntity<Persona> getPersonaById(@PathVariable int id){
		Optional<Persona> persona = service.getPersonaById(id);
		if (persona.isPresent()) {
			//Retorna 200 OK
			return ResponseEntity.ok(persona.get());
		}else {
			// retorna 404 not found
			return ResponseEntity.notFound().build();
		}
	}
	
	// POST
	// {"nombre":"Libra","telefono":"9090900"}
	@PostMapping
	public ResponseEntity<Persona> agregarPersona(@RequestBody Persona persona){
		persona = service.savePersona(persona);
		return new ResponseEntity<>(persona,HttpStatus.CREATED);
	}
	
	// PUT
	// {"nombre":"LIBRA","telefono":"9090900100"}
	@PutMapping("{id}")
	public ResponseEntity<Persona> modificarPersona(@RequestBody Persona persona,@PathVariable int id){
		persona.setId(id);
		persona = service.savePersona(persona);
		
		return new ResponseEntity<>(persona,HttpStatus.CREATED);
	}
	
	// DELETE :  http://localhost:7575/personas/300
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarPersona(@PathVariable int id){
		Optional<Persona> persona = service.getPersonaById(id);
		
		if (persona.isPresent()) {
			service.deletePersona(id);
			
			return ResponseEntity.ok().build();
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
}
