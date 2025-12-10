package com.persona.controller;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.persona.modelo.Persona;

@SpringBootTest
@AutoConfigureMockMvc
public class PersonaControllerPruebasDeIntegracion {
	
	@Autowired
	private MockMvc mockMvc;
	
	@BeforeEach
	public void setup() {
		/*
		 * INICIALIZA O CARGA LA BD, LIMPIA LA BD. CREA UNA BD DE PRUEBA, ETC...
		 */
	}
	
	/*
	 * 
	@Test
	public void testListarPersonas() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.get("/personas/listar"))
		// CODIGO STATUS SERVER 200 OK
		.andExpect(status().isOk())
		// ASEGURA QUE SEAUN ARREGLO ELQUE SE DEVUELVE
		.andExpect(MockMvcResultMatchers.jsonPath("$").isArray())
		// ASEGURA QUE LARESPUESTA NO ESTEVACÍA
		.andExpect(MockMvcResultMatchers.jsonPath("$").isNotEmpty());
	}
	*/
	
	/*
	 * 
	 */
	@Test
	public void testAgregarPersona() throws Exception{
		Persona persona = new Persona();
		persona.setNombre("Isai");
		persona.setTelefono("7777");
		
		mockMvc.perform(MockMvcRequestBuilders.post("/personas")
				.contentType("application/json")
				.content("{\"nombre\":\"Isai\",\"telefono\":\"7777\"}"))
		.andExpect(status().isOk())
		.andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("Isai"))
		.andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("7777"));

	}
	
	/*
	 * 
	@Test
	public void testGetPersonaById() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.get("/persona/1"))
		.andExpect(status().isOk())
		.andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1));
	}
	*/
	
	/*
	 * 
	@Test
	public void testModificarPersona() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.put("/personas/1")
				.contentType("application/json")
				.content("{\"nombre\":\"Isai\",\"telefono\":\"7777\"}"))
		.andExpect(status().isCreated())
		.andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("Isai"))
		.andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("7777"));
	}
	 */

	
	/*
	 * 
	@Test
	public void testEliminarPersona() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.delete("/personas/1"))
		.andExpect(status().isOk());
	}
	 */
	
}
