package com.tiendaSJS.controller;


import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.view.RedirectView;

import com.tiendaSJS.model.Cliente;
import com.tiendaSJS.repository.IClienteRepository;
import com.tiendaSJS.repository.ITipoClienteRepository;

import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

@Controller
public class ClienteController {
	
	@GetMapping("/InicioCliente")
	public String abrirPagCInicioCliente() {
		
		return "CInicioCliente";
	}
	
	@Autowired
	private ITipoClienteRepository repoTipoCli;
	
	@Autowired
	private IClienteRepository repoCliente;
	
	@Autowired
	private DataSource dataSource;
	
	@Autowired
	private ResourceLoader resourceLoader;
	
	
	@GetMapping("/ConsultarClientes")
	public String abrirPagTConsultarClientes(Model model) {
		var cliente = new Cliente();
		model.addAttribute("cliente", cliente);
		model.addAttribute("lstTipoCliente",repoTipoCli.findAll());
		model.addAttribute("lstCliente",repoCliente.findAll());
		
		return "TConsultarClientes";
	}
	
	
	@GetMapping("/EditarCliente/{cod_cli}")
	@ResponseBody
	public Cliente EditarCliente(@PathVariable String cod_cli,Model model) {
		
		model.addAttribute("lstTipoCliente", repoTipoCli.findAll());
		
		return repoCliente.findById(cod_cli).get();
	}
	
	 @PostMapping("/EliminarCliente")
	 public RedirectView EliminarCliente(@ModelAttribute Cliente c, Model model) {
		 try {
			 System.out.println("error, no funca" + c);
			 repoCliente.deleteById(c.getCod_cli());
		 }
		 catch (Exception e) {
			// TODO: handle exception
		 }	 
		 return new RedirectView("/ConsultarClientes");
	 }
	
	
	 @PostMapping("/AgregarCliente")
	 public RedirectView AgregarCliente(@ModelAttribute Cliente c, Model model) {
		 try {
			 repoCliente.save(c);
		 }
		 catch (Exception e) {
			// TODO: handle exception
		 }	 
		 return new RedirectView("/ConsultarClientes");
	 } 
	 
	 @GetMapping("/BuscarCliente")
	 public String Buscar(
			 
		@RequestParam(name = "cod_cli",required = false) String cod_cli,	
		@RequestParam(name = "cod_tip_cli", required = false) Integer cod_tip_cli,
		@RequestParam(name = "btnOpcion",required = false) String op,
		Model model) {
		 
		 if (op.equals("fil")) {
			 return "redirect:/filtros?codigo=" + cod_cli;
		 }
		 
		 var cliente = new Cliente();
		 model.addAttribute("cliente", cliente);
		 model.addAttribute("lstTipoCliente", repoTipoCli.findAll());
		 
		 var clientesEncontrados = new ArrayList<Cliente>();
		 var clienteBuscado = repoCliente.findById(cod_cli); 
		 if (!clienteBuscado.isEmpty())  {
			 clientesEncontrados.add(clienteBuscado.get());
		 }
		 
		 model.addAttribute("lstCliente", clientesEncontrados);
	     return "TConsultarClientes";
	 }
	 
	 @GetMapping("/filtros")
	 public void filtroClientes(HttpServletResponse response,
			 @RequestParam(name = "codigo",required = false) String codigo) {
		 	response.setHeader("Content-Disposition", "inline;");
		 	response.setContentType("application/pdf");
		 
		 try {
			 HashMap<String, Object> parametros = new HashMap<>();
			 parametros.put("codigo", codigo);
			 System.out.println("error, no funca" + parametros);
			 String ru = resourceLoader.getResource("classpath:FiltroClientes.jasper").getURI().getPath();
			 JasperPrint jasperPrint = JasperFillManager.fillReport(ru, parametros, dataSource.getConnection());
			 OutputStream outStream = response.getOutputStream();
			 JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
		 }
		 catch (Exception e) {
			 e.printStackTrace();
		 }
	 }
	 
	 // LOGIN-----------------------------------------------------------------------
	 
	 @PostMapping("/loginClientes")
		public String loginClientes(
				
				@RequestParam(name = "txtUsuario") String usuario,

				@RequestParam(name = "txtClave") String password,
				
				Model model) {
			
				System.out.println(usuario + " " + password);
				
				Cliente c = repoCliente.findByLoginAndPassword(usuario, password);
				System.out.println(c);

			if (c !=null) {

				model.addAttribute("mensaje", "Bienvenido " + c.getNom_cli());
				model.addAttribute("cssmensaje", "alert alert-success");
				 return "redirect:/InicioCliente";

			} else {

				model.addAttribute("mensaje", "Error de inicio de sesión");
				model.addAttribute("cssmensaje", "alert alert-danger");
				return "LoginCliente";

			}

			// Retornar la vista "login"
		}
	 
}
