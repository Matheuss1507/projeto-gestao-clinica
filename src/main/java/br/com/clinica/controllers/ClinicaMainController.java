package br.com.clinica.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ClinicaMainController {

	@GetMapping({ "/", "" })
	public String index() {
		return "index_clinica";
	}
}