package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.dto.EmpresaDTO;
import br.com.tecnologia.sistema.geral.service.EmpresaService;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import jakarta.annotation.security.PermitAll;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

public class EmpresaController {
	
	@Autowired
	private EmpresaService dao;

	@GetMapping(path = "/getById")
	public EmpresaDTO getById(@RequestParam Long empCodigo){
		return dao.getByIdDto(empCodigo);
	}

	@PostMapping(path = "/getAllPaginado")
	public ResponseEntity<Page<EmpresaDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
		return ResponseEntity.ok(dao.getAllPaginado(paginacao));
	}

	@DeleteMapping(path = "/delete")
	public void delete(@RequestParam Long empCodigo){
		dao.delete(empCodigo);
	}

	@GetMapping(path = "/desativar")
	public void desativar(@RequestParam Long empCodigo){
		dao.desativar(empCodigo);
	}

	@GetMapping(path = "/getAll")
	public ResponseEntity<List<EmpresaDTO>> getAll(){
		return ResponseEntity.ok(dao.getAll());
	}

	@PostMapping(path = "/salvar")
	public ResponseEntity<EmpresaDTO> salvar(@RequestBody EmpresaDTO empresa){
		return ResponseEntity.ok(dao.salvar(empresa));
	}
}
