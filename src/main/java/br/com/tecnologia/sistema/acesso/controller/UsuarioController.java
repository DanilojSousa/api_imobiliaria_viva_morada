package br.com.tecnologia.sistema.acesso.controller;

import br.com.tecnologia.sistema.acesso.dto.UsuarioAlterarSenhaDTO;
import br.com.tecnologia.sistema.acesso.dto.UsuarioDTO;
import br.com.tecnologia.sistema.acesso.service.UsuarioService;
import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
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
@RequestMapping(path = "/usuario")
@RequiredArgsConstructor
public class UsuarioController {
	@Autowired
	private UsuarioService dao;

	@PostMapping("/salvar")
	public ResponseEntity<UsuarioDTO> salvar(@RequestBody @Valid UsuarioDTO usuario) {
		return new ResponseEntity<>(dao.salvar(usuario), HttpStatus.OK);
	}

	@GetMapping("/getById")
	public ResponseEntity<UsuarioDTO> getByIdDTO(@RequestParam Long usrCodigo) {
		return new ResponseEntity<>(dao.getByIdDTO(usrCodigo), HttpStatus.OK);
	}
	@PutMapping("/alterarSenha")
	public void alterarSenha(@RequestBody @Valid UsuarioAlterarSenhaDTO usuarioAlterarSenhaDTO) {
		dao.aletrarSenha(usuarioAlterarSenhaDTO);
	}
	@GetMapping(path = "/desativar")
	public void desativar(@RequestParam Long usrCodigo){
		dao.desativar(usrCodigo);
	}
	@PostMapping(path = "/getAllPaginado")
	public ResponseEntity<Page<UsuarioDTO>> getAllPaginado(@RequestBody PaginacaoDTO paginacao){
		return ResponseEntity.ok(dao.getAllPaginado(paginacao));
	}
	@GetMapping(path = "/delete")
	public void delete(@RequestParam Long usrCodigo){
		dao.delete(usrCodigo);
	}

	@GetMapping("/getAll")
	public ResponseEntity<List<UsuarioDTO>> getAll() {
		return new ResponseEntity<>(dao.getAll(), HttpStatus.OK);
	}

	@GetMapping("/getImagem")
	public ResponseEntity<ByteArrayResource> imagem(@PathParam("usrCodigo") Integer usrCodigo) {
		try{
			ByteArrayResource resource = new ByteArrayResource(dao.getByImagem(usrCodigo));

			return ResponseEntity.ok()
					.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"usrCodigo" + usrCodigo + ".png\"")
					.contentType(MediaType.IMAGE_PNG)
					.body(resource);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}
}
