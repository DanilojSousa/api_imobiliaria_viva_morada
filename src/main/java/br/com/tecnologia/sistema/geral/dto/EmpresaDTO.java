package br.com.tecnologia.sistema.geral.dto;

import br.com.tecnologia.sistema.geral.model.EmpresaEntity;
import br.com.tecnologia.sistema.pessoa.dto.*;
import br.com.tecnologia.sistema.pessoa.model.*;
import lombok.Data;

import java.util.Base64;
import java.util.Optional;

@Data
public class EmpresaDTO {

	private Long empCodigo;
	private String empRazaoSocial;
	private String empCnpj;
	private String empIe;
	private String empFantasia;
	private String empLogo;
	private String empIcone;
	private RedeSocialDTO redeSocial;
	private ContatoDTO contato;
	private EmailDTO email;
	private SituacaoDTO situacao;
	private EnderecoDTO endereco;

	public EmpresaDTO() {
	}

	public EmpresaDTO(EmpresaEntity empresa, ContatoEntity contato, RedeSocialEntity redeSocial, EmailEntity email, EnderecoEntity endereco) {
		if(empresa.getEmpLogo() != null) {
			this.empLogo = Base64.getEncoder().encodeToString(empresa.getEmpLogo());
		}
		this.empCodigo = empresa.getEmpCodigo();
		if(empresa.getEmpIcone() != null){
			this.empIcone = Base64.getEncoder().encodeToString(empresa.getEmpIcone());
		}
		this.empRazaoSocial = empresa.getEmpRazaoSocial();
		this.empFantasia = empresa.getEmpFantasia();
		this.empCnpj = empresa.getEmpCnpj();
		this.redeSocial = new RedeSocialDTO(redeSocial);
		this.contato = new ContatoDTO(contato);
		this.email = new EmailDTO(email);
		this.situacao = new SituacaoDTO(empresa.getSituacao());
		this.endereco = new EnderecoDTO(endereco);
	}
	public EmpresaDTO(EmpresaEntity empresa) {
		if(empresa.getEmpLogo() != null) {
			this.empLogo = Base64.getEncoder().encodeToString(empresa.getEmpLogo());
		}
		this.empCodigo = empresa.getEmpCodigo();
		if(empresa.getEmpIcone() != null){
			this.empIcone = Base64.getEncoder().encodeToString(empresa.getEmpIcone());
		}
		this.empRazaoSocial = empresa.getEmpRazaoSocial();
		this.empFantasia = empresa.getEmpFantasia();
		this.empCnpj = empresa.getEmpCnpj();
		this.situacao = new SituacaoDTO(empresa.getSituacao());
	}
}
