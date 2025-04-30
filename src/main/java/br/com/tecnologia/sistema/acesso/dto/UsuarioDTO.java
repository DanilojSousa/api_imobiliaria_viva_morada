package br.com.tecnologia.sistema.acesso.dto;

import br.com.tecnologia.sistema.acesso.enuns.RoleEnum;
import br.com.tecnologia.sistema.acesso.model.UsuarioContatoEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioEmailEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioEnderecoEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.geral.dto.EmpresaDTO;
import br.com.tecnologia.sistema.pessoa.dto.*;;
import lombok.Data;

import java.util.Base64;
import java.util.Date;

@Data
public class UsuarioDTO {

    private Long usrCodigo;
    private Date usrNascimento;
    private String usrNome;
    private String usrLogin;
    private String usrPassword;
    private String usrCpf;
    private EmailDTO email;
    private String usrImagem;
    private SituacaoDTO situacao;
    private String id_google;
    private EnderecoDTO endereco;
    private RedeSocialDTO redeSocial;
    private ContatoDTO contato;
    private String roles;
    private EmpresaDTO empresa;
    private String usrCreci;

    public UsuarioDTO() {
    }

    public UsuarioDTO(UsuarioEntity usuario) {
        this.usrNascimento = usuario.getUsrNascimento();
        this.usrNome = usuario.getUsrNome();
        this.usrLogin = usuario.getUsrLogin();
        this.usrCpf = usuario.getUsrCpf();
        this.usrImagem = usuario.getUsrImagem() != null ? Base64.getEncoder().encodeToString(usuario.getUsrImagem()) : null;
        this.situacao = new SituacaoDTO(usuario.getSituacao());
        this.id_google = usuario.getId_google();
        this.usrPassword = usuario.getUsrPassword();
        this.roles = usuario.getRole().getRole();
        this.usrCodigo = usuario.getUsrCodigo();
        this.empresa = new EmpresaDTO(usuario.getEmpresa());
        this.usrCreci = usuario.getUsrCreci();
    }
    public UsuarioDTO(UsuarioEntity usuario, UsuarioEnderecoEntity usuarioEndereco,
                      UsuarioContatoEntity usuarioContato, UsuarioEmailEntity usuarioEmail) {
        this.usrNascimento = usuario.getUsrNascimento();
        this.usrNome = usuario.getUsrNome();
        this.usrLogin = usuario.getUsrLogin();
        this.usrCpf = usuario.getUsrCpf();
        this.usrImagem = usuario.getUsrImagem() != null ? Base64.getEncoder().encodeToString(usuario.getUsrImagem()) : null;
        this.situacao = new SituacaoDTO(usuario.getSituacao());
        this.id_google = usuario.getId_google();
        if(usuarioEndereco != null) {
            this.endereco = new EnderecoDTO(usuarioEndereco.getEndereco());
        }
        if(usuarioContato != null){
            this.contato = new ContatoDTO(usuarioContato.getContato());
        }
        this.usrPassword = usuario.getUsrPassword();
        if(usuarioEmail != null) {
            this.email = new EmailDTO(usuarioEmail.getEmail());
        }
        this.roles = usuario.getRole().getRole();
        this.usrCodigo = usuario.getUsrCodigo();
        this.empresa = new EmpresaDTO(usuario.getEmpresa());
        this.usrCreci = usuario.getUsrCreci();
    }

    public UsuarioDTO(Long usrCodigo, Date usrNascimento, String usrNome, String usrLogin,
                      String usrPassword, String usrCpf, EmailDTO email, byte[] usrImagem,
                      SituacaoDTO situacao, String id_google, EnderecoDTO endereco, ContatoDTO contato, RoleEnum roles, String usrCreci) {
        this.usrCodigo = usrCodigo;
        this.usrNascimento = usrNascimento;
        this.usrNome = usrNome;
        this.usrLogin = usrLogin;
        this.usrPassword = usrPassword;
        this.usrCpf = usrCpf;
        this.email = email;
        this.usrImagem = usrImagem != null ? Base64.getEncoder().encodeToString(usrImagem) : null;
        this.situacao = situacao;
        this.id_google = id_google;
        this.endereco = endereco;
        this.contato = contato;
        this.roles = roles.getRole();
        this.usrCreci = usrCreci;
    }

}
