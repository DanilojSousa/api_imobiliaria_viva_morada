package br.com.tecnologia.sistema.acesso.service;

import br.com.tecnologia.sistema.acesso.dto.UsuarioAlterarSenhaDTO;
import br.com.tecnologia.sistema.acesso.dto.UsuarioDTO;
import br.com.tecnologia.sistema.acesso.enuns.RoleEnum;
import br.com.tecnologia.sistema.acesso.model.*;
import br.com.tecnologia.sistema.geral.service.EmpresaService;
import br.com.tecnologia.sistema.acesso.repository.UsuarioRepository;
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

	public UserDetails findByUsrLogin(String usrLogin){
		return dao.findByUsrLogin(usrLogin);
	}
	public UserDetails findByUsrPassword(String usrPassword){
		return dao.findByUsrPassword(usrPassword);
	}

	public UsuarioDTO salvar(UsuarioDTO usuario) {

        ExecutorService executorService = Executors.newFixedThreadPool(4);

		UsuarioEntity user = new UsuarioEntity();
		if(usuario.getUsrCodigo() != null){
			user.setUsrCodigo(usuario.getUsrCodigo());
			user.setUsrPassword(usuario.getUsrPassword());
		}else{
			user.setUsrPassword(new BCryptPasswordEncoder().encode(usuario.getUsrPassword()));
		}
		user.setRole(usuario.getRoles().equals("admin") ? RoleEnum.ADMIN : RoleEnum.USER);
		user.setUsrDelete(false);
		user.setUsrDataRegistro(new Date());
		user.setUsrCpf(usuario.getUsrCpf());
		user.setUsrImagem(usuario.getUsrImagem() != null ? Base64.getDecoder().decode(usuario.getUsrImagem()) : null);
		user.setUsrLogin(usuario.getUsrLogin());
		user.setUsrNome(usuario.getUsrNome());
		user.setUsrNascimento(usuario.getUsrNascimento());
		user.setSituacao(situacaoService.findById(usuario.getSituacao().getStcCodigo()));
		user.setEmpresa(empresaService.getById(usuario.getEmpresa().getEmpCodigo()));
		user.setUsrCreci(usuario.getUsrCreci());
		user = dao.save(user);

		UsuarioEntity finalUser = user;
		Future<?> emailFuture = executorService.submit(() ->
				emailService.salvarEmail(usuario.getEmail(), finalUser));
        Future<?> enderecoFuture = executorService.submit(() ->
				usuarioEnderecoService.salvarEndereco(enderecoService.getById(usuario.getEndereco().getEndCodigo()), finalUser));
        Future<?> contatoFuture = executorService.submit(() ->
				contatoService.salvarContato(usuario.getContato(), finalUser));
        //Future<?> redeSocialFuture = executorService.submit(()
		//   -> redeSocialService.salvarRedeSocial(usuario.getRedeSocial(), finalUser))

		try {
			emailFuture.get();
			enderecoFuture.get();
			contatoFuture.get();
			//redeSocialFuture.get();
		} catch (Exception e) {
			e.printStackTrace();
			// Tratar erros conforme necessário
		} finally {
			executorService.shutdown();
		}


		return getByIdDTOSalvo(user.getUsrCodigo());
	}


	public void excluir(UsuarioEntity usuario) {
		dao.delete(usuario);
	}

	public UsuarioDTO getByIdDTO(Long usrCodigo) {
		return dao.getByIdDtoGeral(usrCodigo).orElse(null);
	}

	public void aletrarSenha(UsuarioAlterarSenhaDTO usuarioAlterarSenhaDTO) {
		UsuarioEntity user = dao.findById(usuarioAlterarSenhaDTO.getUsrCodigo()).orElse(null);
		if(user != null){
			user.setUsrPassword(new BCryptPasswordEncoder().encode(usuarioAlterarSenhaDTO.getUsrPassword()));
			dao.save(user);
		}
	}
	public UsuarioEntity getById(Long usrCodigo){
		return dao.findById(usrCodigo).orElse(null);
	}

    public void desativar(Long usrCodigo) {
		UsuarioEntity usuario = getById(usrCodigo);
		usuario.setSituacao(usuario.getSituacao().getStcCodigo() == 1 ? situacaoService.findById(2L) : situacaoService.findById(1L));
		dao.save(usuario);
    }

	public Page<UsuarioDTO> getAllPaginado(PaginacaoDTO paginacao) {
		Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
		return dao.getAllPaginado(pageable);
	}

	@Transactional
	public void delete(Long usrCodigo) {
		ExecutorService executorService = Executors.newFixedThreadPool(4);
		Future<?> emailFuture = executorService.submit(() -> emailService.delete(usrCodigo));
		Future<?> enderecoFuture = executorService.submit(() -> usuarioEnderecoService.deleteUsrCodigo(usrCodigo));
		Future<?> contatoFuture = executorService.submit(() -> contatoService.delete(usrCodigo));
		Future<?> redeSocialFuture = executorService.submit(() -> redeSocialService.delete(usrCodigo));

		try {
			emailFuture.get();
			enderecoFuture.get();
			contatoFuture.get();
			redeSocialFuture.get();
		} catch (Exception e) {
			e.printStackTrace();
			// Tratar erros conforme necessário
		} finally {
			executorService.shutdown();
		}

		dao.delete(getById(usrCodigo));
	}

    public List<UsuarioDTO> getAll() {
		return dao.getAll();
    }
	public UsuarioDTO getByIdDTOSalvo(Long usrCodigo) {
		return dao.getByIdDtoSalvo(usrCodigo).orElse(null);
	}

    public byte[] getByImagem(Integer usrCodigo) {
		return dao.getByImagem(usrCodigo);
    }

    public byte[] getImagemPorUsrCodigo(Long usrCodigo) {
		return dao.getImagemPorUsrCodigo(usrCodigo);
    }
}
