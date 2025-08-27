package br.com.tecnologia.sistema.geral.service;

import br.com.tecnologia.sistema.geral.dto.EmpresaDTO;
import br.com.tecnologia.sistema.geral.dto.EmpresaEnderecoDTO;
import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.geral.repository.EmpresaRepository;
import br.com.tecnologia.sistema.pessoa.enums.SituacaoEnum;
import br.com.tecnologia.sistema.pessoa.model.SituacaoEntity;
import br.com.tecnologia.sistema.pessoa.service.*;
import br.com.tecnologia.sistema.imovel.dto.PaginacaoDTO;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private ExecutorService executorService;

	public EmpresaDTO getByIdDto(Long empCodigo) {
		return dao.getByIdDto(empCodigo);
	}

	public EmpresaEntity getById(Long empCodigo) {
		return dao.findById(empCodigo)
				  .orElseThrow(() -> new IllegalArgumentException("Empresa não encontrado"));
	}

    public Page<EmpresaDTO> getAllPaginado(PaginacaoDTO paginacao) {
		Pageable pageable = PageRequest.of(paginacao.getPage(), paginacao.getSize());
		return dao.getAllPaginado(pageable);
    }

	@Transactional
	public void delete(Long empCodigo) {
		List<Future<?>> futures = List.of(
			executorService.submit(() -> emailService.deleteEmpresa(empCodigo)),
			executorService.submit(() -> empresaEnderecoService.deleteEmpresa(empCodigo)),
			executorService.submit(() -> contatoService.deleteEmpresa(empCodigo)),
			executorService.submit(() -> redeSocialService.deleteEmpresa(empCodigo))
		);
		futures.forEach(f ->{
			try {
				f.get();
			} catch (Exception e) {
				throw new IllegalArgumentException("Erro ao deletar a Empresa [ERROR]: "+e.getMessage());
			}
		});
		dao.delete(getById(empCodigo));
	}

	@Transactional
	public void desativar(Long empCodigo) {
		List<EmpresaEntity> listaEmpresa = dao.findAll();
		SituacaoEntity situacaoAtivo = situacaoService.findById(SituacaoEnum.ATIVO.getCodigo());
		SituacaoEntity situacaoInativo = situacaoService.findById(SituacaoEnum.INATIVO.getCodigo());
		listaEmpresa.forEach(empresa -> {
			if (empresa.getEmpCodigo().equals(empCodigo)) {
				empresa.setSituacao(situacaoAtivo);
			} else {
				empresa.setSituacao(situacaoInativo);
			}
		});
		dao.saveAll(listaEmpresa);
	}

    public List<EmpresaDTO> getAll() {
		return dao.getAll();
    }

    public EmpresaDTO salvar(EmpresaDTO empresa) {

		EmpresaEntity emp = modelMapper.map(empresa, EmpresaEntity.class);
		if (empresa.getEmpCodigo() != null) {
			emp.setEmpCodigo(empresa.getEmpCodigo());
			emp.setSituacao(situacaoService.findById(empresa.getSituacao().getStcCodigo()));
		} else {
			emp.setSituacao(situacaoService.findById(SituacaoEnum.INATIVO.getCodigo()));
			emp.setEmpDelete(false);
		}
		emp = dao.save(emp);
		EmpresaEntity finalEmp = emp;
		List<Future<?>> futures = List.of(
				executorService.submit(() -> emailService.salvarEmailEmpresa(empresa.getEmail(), finalEmp)),
				executorService.submit(() -> empresaEnderecoService.salvarEnderecoEmpresa(enderecoService.getById(empresa.getEndereco().getEndCodigo()), finalEmp)),
				executorService.submit(() -> contatoService.salvarContatoEmpresa(empresa.getContato(), finalEmp)),
				executorService.submit(() -> redeSocialService.salvarRedeSocialEmpresa(empresa.getRedeSocial(), finalEmp))
		);
		futures.forEach(f -> {
			try {
				f.get();
			} catch (Exception e) {
				throw new IllegalArgumentException("Erro ao salvar a Empresa [ERROR]: " + e.getMessage());
			}
		});
		return new EmpresaDTO(emp);
	}

	public EmpresaDTO getByAtivo() {
		return dao.getByAtivo(PageRequest.of(0, 1))
				  .stream()
				  .findFirst()
				  .orElse(null);
	}

	public EmpresaDTO getByAtivoCompleto() {
		return dao.getByAtivoCompleto(PageRequest.of(0, 1))
				  .stream()
				  .findFirst()
				  .orElse(null);
	}

    public byte[] getByImagem(Long empCodigo) {
		return dao.getByImagem(empCodigo);
    }

    public byte[] getByIcone(Integer empCodigo) {
		return dao.getByIcone(empCodigo);
    }

	public EmpresaEnderecoDTO getByEmpresaEndereco(){
		return dao.getByEmpresaEndereco();
	}

	public byte[] getByImagemEmpresaAtivo() {
		return dao.getByImagemEmresaAtivo(PageRequest.of(0, 1))
				  .stream()
				  .findFirst()
				  .orElse(null);
	}
	public byte[] getByIconeEmpresaAtivo() {
		return dao.getByIconeEmresaAtivo(PageRequest.of(0, 1))
				  .stream()
				  .findFirst()
				  .orElse(null);
	}
}

