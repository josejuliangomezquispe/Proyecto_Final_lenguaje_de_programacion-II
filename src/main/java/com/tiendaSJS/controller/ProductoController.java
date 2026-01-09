package com.tiendaSJS.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.tiendaSJS.model.Producto;
import com.tiendaSJS.repository.ICategoriaRepository;
import com.tiendaSJS.repository.IMarcaRepository;
import com.tiendaSJS.repository.IProductoRepository;

@Controller
public class ProductoController {
	@Autowired
	private ICategoriaRepository repoCate;
	@Autowired
	private IMarcaRepository repoMarca;
	@Autowired
	private IProductoRepository repoProd;
	
	@GetMapping("/ConsultarProductos")
	public String abrirPagTConsultarProductos(Model model) {
		
		model.addAttribute("lstCategoria",repoCate.findAll());
		model.addAttribute("lstMarca",repoMarca.findAll());
		model.addAttribute("lstProducto",repoProd.findAll());
		model.addAttribute("producto", new Producto());

		return "TConsultarProductos";
	}
	
	@GetMapping("/CConsultarProductos")
	public String abrirPagCConsultarProductos(Model model) {
		
		model.addAttribute("lstCategoria",repoCate.findAll());
		model.addAttribute("lstMarca",repoMarca.findAll());
		model.addAttribute("lstProducto",repoProd.findAll());
		model.addAttribute("producto", new Producto());
		
		return "CConsultarProductos";
	}
	//------------------------------------------------------------
	@GetMapping("/createProdc")
	public String createProdc(Model model) {
	model.addAttribute("lstCategoria",repoCate.findAll());
	model.addAttribute("lstMarca",repoMarca.findAll());
	model.addAttribute("lstProducto",repoProd.findAll());
	model.addAttribute("producto", new Producto());
	
	return "TCreateProducto";
	}
	
	@PostMapping("/grabProdc")
	public String grabProdc(@ModelAttribute Producto p, Model model) {
		try {
			repoProd.save(p);
			model.addAttribute("mensaje", "Registrado correctamente");
			model.addAttribute("cssmensaje", "alert alert-success");
		} catch(Exception e) {
			model.addAttribute("mensaje", "Error al registrar");
			model.addAttribute("cssmensaje", "alert alert-danger");
		}
		
		model.addAttribute("producto", p);
		
		return "TCreateProducto";
	}
	//------------------------------------------------------------
	@GetMapping("/editProd/{cod_pro}")
	public String editarProducto(@PathVariable String cod_pro, Model model) {
		Producto p = repoProd.findById(cod_pro).get();
		model.addAttribute("producto", p);
		model.addAttribute("lstCategoria",repoCate.findAll());
		model.addAttribute("lstMarca",repoMarca.findAll());
		model.addAttribute("lstProducto",repoProd.findAll());
		return "TEditProducto";
	}
	@PostMapping("/grabarProd")
	public String grabarProducto(@ModelAttribute Producto producto, Model model) {
		try {
			repoProd.save(producto);
			model.addAttribute("mensaje","Datos Actualizados satisfactoriamente");
			model.addAttribute("cssmensaje","alert alert-success");
		} catch (Exception e) {
			model.addAttribute("mensaje","Error al actualizar");
			model.addAttribute("cssmensaje","alert alert-danger");
		}
		
		return "TEditProducto";
		
	}
	//------------------------------------------------------------
	@GetMapping("/deleteProd/{cod_pro}")
	public String deleteProducto(@PathVariable String cod_pro, Model model) {
		Producto p = repoProd.findById(cod_pro).get();
		model.addAttribute("producto", p);
		model.addAttribute("lstCategoria",repoCate.findAll());
		model.addAttribute("lstMarca",repoMarca.findAll());
		model.addAttribute("lstProducto",repoProd.findAll());
		return "TDeleteProducto";
	}
	@PostMapping("/eliminarProd")
	public String eliminarTrabajador(@ModelAttribute Producto producto, Model model) {
		try {
			repoProd.delete(producto);
			model.addAttribute("mensaje","Datos eliminados satisfactoriamente");
			model.addAttribute("cssmensaje","alert alert-success");
		} catch (Exception e) {
			model.addAttribute("mensaje","Error al eliminar los dato");
			model.addAttribute("cssmensaje","alert alert-danger");
		}
		
		return "TDeleteProducto";
		
	}
	
}
