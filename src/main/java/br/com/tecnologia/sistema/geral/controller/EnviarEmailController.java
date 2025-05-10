package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.dto.EnviarEmailDTO;
import br.com.tecnologia.sistema.geral.model.EnviarEmailEntity;
import br.com.tecnologia.sistema.geral.service.EnviarEmailService;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/email")
public class EnviarEmailController {

	@Autowired
	private EnviarEmailService dao;

	@DeleteMapping(value = "/delete/{id}")
	public void delete(@PathVariable(value = "id") Long id) {
		dao.excluir(dao.getById(id));
	}
	
	@GetMapping(path = "/getAll")
	public List<EnviarEmailEntity> getAll() {
		return dao.getAll();
	}
	
	@GetMapping(path = "/getById")
	public EnviarEmailEntity getById(Long id) {
		return  dao.getById(id);
	}

}
