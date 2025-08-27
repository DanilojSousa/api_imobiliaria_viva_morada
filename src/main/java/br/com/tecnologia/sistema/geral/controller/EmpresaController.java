package br.com.tecnologia.sistema.geral.controller;

import br.com.tecnologia.sistema.geral.dto.EmpresaDTO;
import br.com.tecnologia.sistema.geral.dto.EmpresaEnderecoDTO;
import br.com.tecnologia.sistema.geral.service.EmpresaService;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(path="/empresa")
public class EmpresaController {
	
	@Autowired
	private EmpresaService empresaService;

	@PostMapping("/filter")
	public ResponseEntity<Page<EmpresaDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
		return ResponseEntity.ok(empresaService.getAllPaginado(paginacao));
	}

	@DeleteMapping("/{empCodigo}")
	public void delete(@PathVariable Long empCodigo){
		empresaService.delete(empCodigo);
	}

	@GetMapping("/desativar/{empCodigo}")
	public void desativar(@PathVariable Long empCodigo){
		empresaService.desativar(empCodigo);
	}

	@GetMapping
	public ResponseEntity<List<EmpresaDTO>> getAll(){
		return ResponseEntity.ok(empresaService.getAll());
	}

	@PostMapping
	public ResponseEntity<EmpresaDTO> salvar(@RequestBody EmpresaDTO empresa){
		return ResponseEntity.ok(empresaService.salvar(empresa));
	}
}
