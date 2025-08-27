package br.com.tecnologia.sistema.acesso.service;

import br.com.tecnologia.sistema.acesso.dto.UsuarioAlterarSenhaDTO;
import br.com.tecnologia.sistema.acesso.dto.UsuarioDTO;
import br.com.tecnologia.sistema.acesso.enuns.RoleEnum;
import br.com.tecnologia.sistema.acesso.model.*;
import br.com.tecnologia.sistema.geral.service.EmpresaService;
import br.com.tecnologia.sistema.acesso.repository.UsuarioRepository;
import br.com.tecnologia.sistema.pessoa.enums.SituacaoEnum;
import br.com.tecnologia.sistema.pessoa.service.*;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
@RequiredArgsConstructor
public class UsuarioService {

	@Autowired
	private UsuarioRepository dao;

	@Autowired
	private UsuarioEnderecoService usuarioEnderecoService;
    @Autowired
    private EnderecoService enderecoService;
	@Autowired
	private SituacaoService situacaoService;
	@Autowired
	private EmpresaService empresaService;
	@Autowired
	private EmailService emailService;
	@Autowired
	private ContatoService contatoService;
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private RedeSocialService redeSocialService;
	@Autowired
	private ExecutorService executorService;

	public UserDetails findByUsrLogin(String usrLogin){
		return dao.findByUsrLogin(usrLogin);
	}
	public UserDetails findByUsrPassword(String usrPassword){
		return dao.findByUsrPassword(usrPassword);
	}

	public UsuarioDTO salvar(UsuarioDTO usuario) {
		UsuarioEntity user = modelMapper.map(usuario, UsuarioEntity.class);

		if (usuario.getUsrCodigo() != null) {
			user.setUsrPassword(usuario.getUsrPassword().trim());
		} else {
			user.setUsrDataRegistro(new Date());
		}
		if (!isBCryptHash(user.getPassword())) {
			user.setUsrPassword(new BCryptPasswordEncoder().encode(usuario.getUsrPassword()));
		}
		user.setRole(RoleEnum.fromRole(usuario.getRoles()));
		user.setSituacao(situacaoService.findById(usuario.getSituacao().getStcCodigo()));
		user.setEmpresa(empresaService.getById(usuario.getEmpresa().getEmpCodigo()));
		user = dao.save(user);

		UsuarioEntity finalUser = user;
		List<Future<?>> futures = List.of(
				executorService.submit(() -> emailService.salvarEmail(usuario.getEmail(), finalUser)),
				executorService.submit(() -> usuarioEnderecoService.salvarEndereco(enderecoService.getById(usuario.getEndereco().getEndCodigo()), finalUser)),
				executorService.submit(() -> contatoService.salvarContato(usuario.getContato(), finalUser)),
				executorService.submit(() -> redeSocialService.salvarRedeSocial(usuario.getRedeSocial(), finalUser))
		);

		futures.forEach(f -> {
			try {
				f.get();
			} catch (Exception e) {
				throw new IllegalArgumentException("Erro ao salvar o Usuário [ERROR]: " + e.getMessage());
			}
		});
		return getByIdDTOSalvo(user.getUsrCodigo());
	}
	public void excluir(UsuarioEntity usuario) {
		dao.delete(usuario);
	}

	public UsuarioDTO getByIdDTO(Long usrCodigo) {
		return dao.getByIdDtoGeral(usrCodigo)
				  .orElseThrow(() -> new IllegalArgumentException("Erro ao buscar o Usuário"));
	}
	public void aletrarSenha(UsuarioAlterarSenhaDTO usuarioAlterarSenhaDTO) {
		UsuarioEntity user = dao.findById(usuarioAlterarSenhaDTO.getUsrCodigo())
							    .orElseThrow(() -> new IllegalArgumentException("Erro alterar a senha"));

		if (usuarioAlterarSenhaDTO.getUsrPassword() == null || usuarioAlterarSenhaDTO.getUsrPassword().isBlank()) {
			throw new IllegalArgumentException("A nova senha não pode ser nula ou vazia");
		}
		user.setUsrPassword(new BCryptPasswordEncoder().encode(usuarioAlterarSenhaDTO.getUsrPassword()));
		dao.save(user);
	}
	public UsuarioEntity getById(Long usrCodigo){
		return dao.findById(usrCodigo)
				  .orElseThrow(() -> new IllegalArgumentException("Usuario não encontrado"));
	}
    public void desativar(Long usrCodigo) {
		UsuarioEntity usuario = getById(usrCodigo);
		Long situacaoAtual = SituacaoEnum.fromCodigo(usuario.getSituacao().getStcCodigo()).getCodigo();
		Long novaSituacao = situacaoAtual.equals(SituacaoEnum.ATIVO.getCodigo())
							? SituacaoEnum.INATIVO.getCodigo()
							: SituacaoEnum.ATIVO.getCodigo();

		usuario.setSituacao(situacaoService.findById(novaSituacao));
		dao.save(usuario);
    }

	public Page<UsuarioDTO> getAllPaginado(PaginacaoDTO paginacao) {
		Pageable pageable = PageRequest.of(
				Math.max(paginacao.getPage(), 0),
				Math.max(paginacao.getSize(), 1)
		);
		return Optional.ofNullable(paginacao.getPesquisa())
					   .map(String::trim)
					   .filter(s -> !s.isEmpty())
					   .map(s -> {
						   if (s.matches("\\d+")) {
							   Long usrCodigo = Long.parseLong(s);
							   return dao.getAllPaginado(pageable, usrCodigo);
						   } else {
							   return dao.getAllPaginado(pageable, s);
						   }
					   })
					   .orElseGet(() -> dao.getAllPaginado(pageable));
	}

	@Transactional
	public void delete(Long usrCodigo) {
		List<Future<?>> futures = List.of(
			executorService.submit(() -> emailService.delete(usrCodigo)),
			executorService.submit(() -> usuarioEnderecoService.deleteUsrCodigo(usrCodigo)),
			executorService.submit(() -> contatoService.delete(usrCodigo)),
			executorService.submit(() -> redeSocialService.delete(usrCodigo))
		);
		futures.forEach(f -> {
			try{
				f.get();
			} catch (Exception e) {
				throw new IllegalArgumentException("Erro ao deletar o Usuário: [ERRO] "+e.getMessage());
			}
		});
		dao.delete(getById(usrCodigo));
	}
    public List<UsuarioDTO> getAll() {
		return dao.getAll();
    }
	public UsuarioDTO getByIdDTOSalvo(Long usrCodigo) {
		return dao.getByIdDtoSalvo(usrCodigo)
				  .orElseThrow(() -> new IllegalArgumentException("Usuario salvo não encontrado"));
	}

    public byte[] getByImagem(Long usrCodigo) {
		return dao.getByImagem(usrCodigo);
    }
	public boolean isBCryptHash(String value) {
		return value != null &&
				value.matches("^\\$2[aby]\\$\\d{2}\\$[./A-Za-z0-9]{53}$");
	}
}
