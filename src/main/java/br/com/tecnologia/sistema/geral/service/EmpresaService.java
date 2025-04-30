package br.com.tecnologia.sistema.geral.service;

import br.com.tecnologia.sistema.geral.dto.EmpresaDTO;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.repository.EmpresaRepository;
import br.com.tecnologia.sistema.pessoa.service.*;
import br.com.tecnologia.sistema.produto.dto.PaginacaoDTO;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Service
@RequiredArgsConstructor
public class EmpresaService {

	@Autowired
	private EmpresaRepository dao;
	@Autowired
	private SituacaoService situacaoService;

	@Autowired
	private EmailService emailService;

	@Autowired
	private EnderecoService enderecoService;

	@Autowired
	private EmpresaEnderecoService empresaEnderecoService;

	@Autowired
	private ContatoService contatoService;

	@Autowired
	private RedeSocialService redeSocialService;

	public EmpresaDTO getByIdDto(Long empCodigo) {
		return dao.getByIdDto(empCodigo);
	}

	public EmpresaEntity getById(Long empCodigo) {
		return dao.findById(empCodigo).get();
	}

    public Page<EmpresaDTO> getAllPaginado(PaginacaoDTO paginacao) {
		Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
		return dao.getAllPaginado(pageable);
    }

	@Transactional
	public void delete(Long empCodigo) {
		ExecutorService executorService = Executors.newFixedThreadPool(4);
		Future<?> emailFuture = executorService.submit(() -> emailService.deleteEmpresa(empCodigo));
		Future<?> enderecoFuture = executorService.submit(() -> empresaEnderecoService.deleteEmpresa(empCodigo));
		Future<?> contatoFuture = executorService.submit(() -> contatoService.deleteEmpresa(empCodigo));
		Future<?> redeSocialFuture = executorService.submit(() -> redeSocialService.deleteEmpresa(empCodigo));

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

		dao.delete(getById(empCodigo));
	}

	@Transactional
	public void desativar(Long empCodigo) {
		List<EmpresaEntity> listaEmpresa = dao.findAll();
		listaEmpresa.parallelStream().forEach(empresa -> {
			if(empresa.getEmpCodigo().equals(empCodigo)){
				empresa.setSituacao(situacaoService.findById(1L));
			}else{
				empresa.setSituacao(situacaoService.findById(2L));
			}
			dao.save(empresa);
		});
	}

    public List<EmpresaDTO> getAll() {
		return dao.getAll();
    }

    public EmpresaDTO salvar(EmpresaDTO empresa) {
		EmpresaEntity emp = new EmpresaEntity();
		if (empresa.getEmpCodigo() != null) {
			emp.setEmpCodigo(empresa.getEmpCodigo());
			emp.setSituacao(situacaoService.findById(empresa.getSituacao().getStcCodigo()));
		}else{
			emp.setSituacao(situacaoService.findById(2L));
		}
		emp.setEmpCnpj(empresa.getEmpCnpj());
		emp.setEmpIe(empresa.getEmpIe());
		emp.setEmpDataRegistro(new Date());
		emp.setEmpDelete(false);
		emp.setEmpLogo(empresa.getEmpLogo() != null ? Base64.getDecoder().decode(empresa.getEmpLogo()) : null);
		emp.setEmpRazaoSocial(empresa.getEmpRazaoSocial());
		emp = dao.save(emp);

		return new EmpresaDTO(
				emp,
				contatoService.salvarContatoEmpresa(empresa.getContato(), emp),
				redeSocialService.salvarRedeSocialEmpresa(empresa.getRedeSocial(), emp),
				emailService.salvarEmailEmpresa(empresa.getEmail(), emp),
				empresaEnderecoService.salvarEnderecoEmpresa(enderecoService.getById(empresa.getEndereco().getEndCodigo()), emp).getEndereco()
		);
	}

	public EmpresaDTO getByAtivo() {
		return dao.getByAtivo().get(0);
	}

    public byte[] getByImagem(Integer empCodigo) {
		return dao.getByImagem(empCodigo);
    }
}

