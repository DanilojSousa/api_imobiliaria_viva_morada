package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.dto.EmpresaDTO;
import br.com.tecnologia.sistema.geral.service.EmpresaService;
import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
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
@RestController
@RequestMapping(path="/empresa")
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
	@GetMapping(path = "/delete")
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

	@GetMapping(path = "/getByAtivo")
	public ResponseEntity<EmpresaDTO> getByAtivo(){
		return ResponseEntity.ok(dao.getByAtivo());
	}

	@GetMapping("/imagem")
	public ResponseEntity<ByteArrayResource> imagem(@PathParam("empCodigo") Integer empCodigo) {
		try{
			ByteArrayResource resource = new ByteArrayResource(dao.getByImagem(empCodigo));

			return ResponseEntity.ok()
					.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"empresa_" + empCodigo + ".png\"")
					.contentType(MediaType.IMAGE_PNG)
					.body(resource);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}
}
