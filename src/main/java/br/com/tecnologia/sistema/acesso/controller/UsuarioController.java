package br.com.tecnologia.sistema.acesso.controller;

import br.com.tecnologia.sistema.acesso.dto.UsuarioDTO;
import br.com.tecnologia.sistema.acesso.service.UsuarioService;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/usuario")
public class UsuarioController {
	@Autowired
	private UsuarioService usuarioService;

	@PostMapping
	public ResponseEntity<UsuarioDTO> salvar(@RequestBody @Valid UsuarioDTO usuario) {
		return new ResponseEntity<>(usuarioService.salvar(usuario), HttpStatus.OK);
	}

	@PostMapping("/desativar/{usrCodigo}")
	public void desativar(@PathVariable Long usrCodigo){
		usuarioService.desativar(usrCodigo);
	}

	@PostMapping("/filter")
	public ResponseEntity<Page<UsuarioDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
		return ResponseEntity.ok(usuarioService.getAllPaginado(paginacao));
	}

	@DeleteMapping("/{usrCodigo}")
	public void delete(@PathVariable Long usrCodigo){
		usuarioService.delete(usrCodigo);
	}

	@GetMapping
	public ResponseEntity<List<UsuarioDTO>> getAll() {
		return new ResponseEntity<>(usuarioService.getAll(), HttpStatus.OK);
	}
}
