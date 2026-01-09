package com.tiendaSJS.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProyectoController {
	
	@GetMapping("/LoginTrabajador")
	public String abrirPagLoginTrabajador() {
		
		return "LoginTrabajador";
	}
	
	@GetMapping("/LoginCliente")
	public String abrirPagLoginCliente() {
		
		return "LoginCliente";
	}
	
	@GetMapping("/Home")
	public String abrirPagHome() {
		
		return "Home";
	}
	
	@GetMapping("/About")
	public String abrirPagAbout() {
		
		return "About";
	}
}
