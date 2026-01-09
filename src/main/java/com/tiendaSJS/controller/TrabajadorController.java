package com.tiendaSJS.controller;

import java.io.OutputStream;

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

import com.tiendaSJS.model.Trabajador;
import com.tiendaSJS.repository.ITipoTrabajadorRepository;
import com.tiendaSJS.repository.ITrabajadorRepository;

import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

@Controller
public class TrabajadorController {
	
	@GetMapping("/InicioJefeGeneral")
	public String abrirPagTInicioJefeGeneral() {
		
		return "TInicioJefeGeneral";
	}
	
	@GetMapping("/InicioJefeTienda")
	public String abrirPagTInicioJefeTienda() {
		
		return "TInicioJefeTienda";
	}
	
	@GetMapping("/InicioCajero")
	public String abrirPagTInicioCajero() {
		
		return "TInicioCajero";
	}
	
	
	
	
	
	
	@Autowired
	private ITipoTrabajadorRepository repoTipoTr;
	@Autowired
	private ITrabajadorRepository repoTraba;
	@GetMapping("/ConsultarTrabajadores")
	public String abrirPagTConsultarTrabajadores(Model model) {
		
		model.addAttribute("lstTipoTr",repoTipoTr.findAll());
		model.addAttribute("lstTrabajador",repoTraba.findAll());
		model.addAttribute("trabajador", new Trabajador());
		return "TConsultarTrabajadores";
	}
	
	@GetMapping("/createTratra")
	public String createTratra(Model model) {
		
		model.addAttribute("lstTipoTr",repoTipoTr.findAll());
		model.addAttribute("lstTrabajador",repoTraba.findAll());
				
		model.addAttribute("trabajador", new Trabajador());

		
		return "TCreateTrabajador";
	}
	
	@PostMapping("/grabTratra")
	public String grabTratra(@ModelAttribute Trabajador t, Model model) {
		try {
			repoTraba.save(t);
			model.addAttribute("mensaje", "Registrado correctamente");
			model.addAttribute("cssmensaje", "alert alert-success");
		} catch (Exception e) {
			model.addAttribute("mensaje", "Error al registrar");
			model.addAttribute("cssmensaje", "alert alert-danger");
		}
	
	    model.addAttribute("trabajador", t);

		return "TCreateTrabajador";
	}
	
	@GetMapping("/editTra/{cod_tra}")
	public String editarTrabajador(@PathVariable String cod_tra, Model model) {
		Trabajador t = repoTraba.findById(cod_tra).get();
		model.addAttribute("trabajador", t);
		model.addAttribute("lstTipoTr",repoTipoTr.findAll());
		model.addAttribute("lstTrabajador",repoTraba.findAll());
		return "TEditTrabajador";
	}
	@PostMapping("/grabarTra")
	public String grabarTrabajador(@ModelAttribute Trabajador trabajador, Model model) {
		try {
			repoTraba.save(trabajador);
			model.addAttribute("mensaje","Datos Actualizados satisfactoriamente");
			model.addAttribute("cssmensaje","alert alert-success");
		} catch (Exception e) {
			model.addAttribute("mensaje","Error al actualizar");
			model.addAttribute("cssmensaje","alert alert-danger");
		}
		
		return "TEditTrabajador";
		
	}
	@GetMapping("/deleteTra/{cod_tra}")
	public String deleteTrabajador(@PathVariable String cod_tra, Model model) {
		Trabajador t = repoTraba.findById(cod_tra).get();
		model.addAttribute("trabajador", t);
		model.addAttribute("lstTipoTr",repoTipoTr.findAll());
		model.addAttribute("lstTrabajador",repoTraba.findAll());
		return "TDeleteTrabajador";
	}
	@PostMapping("/eliminarTra")
	public String eliminarTrabajador(@ModelAttribute Trabajador trabajador, Model model) {
		try {
			repoTraba.delete(trabajador);
			model.addAttribute("mensaje","Datos eliminados satisfactoriamente");
			model.addAttribute("cssmensaje","alert alert-success");
		} catch (Exception e) {
			model.addAttribute("mensaje","Error al eliminar los dato");
			model.addAttribute("cssmensaje","alert alert-danger");
		}
		
		return "TDeleteTrabajador";
		
	}
	
	@Autowired
	private DataSource dataSource;
	@Autowired
	private ResourceLoader resourceLoader;

	@GetMapping("/reporteTra")
	public void reporteTra(HttpServletResponse response) {
		response.setHeader("Content-Disposition", "inline;");
		response.setContentType("application/pdf");
		try {
			String ru = resourceLoader.getResource("classpath:FiltroTrabajador.jasper").getURI().getPath();
			JasperPrint jasperPrint = JasperFillManager.fillReport(ru, null, dataSource.getConnection());
			OutputStream outStream = response.getOutputStream();
			JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	// LOGIN-----------------------------------------------------------------------------------------
	@PostMapping("/loginTrabajadores")
	public String loginTrabajadores(
			
			@RequestParam(name = "txtUsuario") String usuario,

			@RequestParam(name = "txtClave") String password,
			
			@RequestParam(name = "cboPosicion") int posicion,
			
			Model model) {
		
			System.out.println(usuario + " " + password + " " + posicion);
			
			Trabajador t = repoTraba.findByLoginAndPasswordAndPosicion(usuario, password, posicion);
			System.out.println(t);	
			
			
			if (t != null) {
				
		        if (t.getPosicion() == 1) {
		            model.addAttribute("mensaje", "Bienvenido " + t.getNom_tra());
		            model.addAttribute("cssmensaje", "alert alert-success");
		            return "redirect:/InicioJefeGeneral";
		        } else if (t.getPosicion() == 2) {
		            model.addAttribute("mensaje", "Bienvenido " + t.getNom_tra());
		            model.addAttribute("cssmensaje", "alert alert-success");
		            return "redirect:/InicioJefeTienda";
		        } else if (t.getPosicion() == 3) {
		            model.addAttribute("mensaje", "Bienvenido " + t.getNom_tra());
		            model.addAttribute("cssmensaje", "alert alert-success");
		            return "redirect:/InicioCajero";
		        }
		    }
			
		    model.addAttribute("mensaje", "Error de inicio de sesión");
		    model.addAttribute("cssmensaje", "alert alert-danger");
		    return "LoginTrabajador";
			


	}
	
}