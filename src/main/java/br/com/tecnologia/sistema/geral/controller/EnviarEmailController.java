package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.model.EnviarEmailEntity;
import br.com.tecnologia.sistema.geral.service.EnviarEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/email")
public class EnviarEmailController {

	@Autowired
	private EnviarEmailService enviarEmailService;

	@DeleteMapping("{evmCodigo}")
	public void delete(@PathVariable Long evmCodigo) {
		enviarEmailService.excluir(enviarEmailService.getById(evmCodigo));
	}
	
	@GetMapping
	public List<EnviarEmailEntity> getAll() {
		return enviarEmailService.getAll();
	}
	
	@GetMapping("/{evmCodigo}")
	public EnviarEmailEntity getById(@PathVariable Long evmCodigo) {
		return  enviarEmailService.getById(evmCodigo);
	}

}
