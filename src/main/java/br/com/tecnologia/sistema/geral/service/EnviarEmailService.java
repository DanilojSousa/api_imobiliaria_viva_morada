package br.com.tecnologia.sistema.geral.service;

import java.util.*;

import br.com.tecnologia.sistema.acesso.model.UsuarioEmailEntity;
import br.com.tecnologia.sistema.acesso.service.UsuarioEmailService;
import br.com.tecnologia.sistema.geral.dto.EnviaEmailExternoDTO;
import br.com.tecnologia.sistema.geral.dto.EnviarEmailDTO;
import br.com.tecnologia.sistema.geral.model.EnviarEmailEntity;
import br.com.tecnologia.sistema.geral.repository.EnviarEmailRepositoy;
import br.com.tecnologia.sistema.pessoa.model.ContatoEntity;
import br.com.tecnologia.sistema.pessoa.model.EmailEntity;
import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import br.com.tecnologia.sistema.pessoa.service.ContatoService;
import br.com.tecnologia.sistema.pessoa.service.EmailService;
import br.com.tecnologia.sistema.acesso.service.UsuarioService;
import br.com.tecnologia.sistema.util.Util;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class EnviarEmailService {

	@Autowired
	private EnviarEmailRepositoy dao;
	@Autowired
	private EmpresaService empresaService;
	@Autowired
	private UsuarioService usuarioService;
	@Autowired
	private EmailService emailService;
	@Autowired
	private UsuarioEmailService usuarioEmailService;
	@Autowired
	private ContatoService contatoService;

	private final String URL_RECUPERAR_SENHA = 	"https://torres-api.com.br/api/email/esqueceuSenha/";

	public EnviarEmailEntity salvar(EnviarEmailDTO email) {
		EnviarEmailEntity enviarEmail = new EnviarEmailEntity();
		enviarEmail.setEmpresa(empresaService.getById(1L));
		enviarEmail.setEvmAssunto(email.getEvmAssunto());
		enviarEmail.setEvmConteudo(email.getEvmConteudo());
		enviarEmail.setEvmData(new Date());
		enviarEmail.setEvmDestinatario(email.getEvmDestinatario());
		enviarEmail.setEvmEnviado(Boolean.FALSE);
		return dao.save(enviarEmail);
	}
	public EnviarEmailEntity salvar(EnviarEmailEntity enviarEmail) {
		return dao.save(enviarEmail);
	}

	public void excluir(EnviarEmailEntity enviarEmail) {
		dao.delete(enviarEmail);
	}

	public List<EnviarEmailEntity> getAll() {
		return dao.findAll();
	}

	public EnviarEmailEntity getById(Long id) {
		return dao.findById(id).orElse(null);
	}

	public void enviarEmail(EnviarEmailEntity enviarEmail) {
        try {
			EmailEntity email = emailService.getPrincipalPorEmpCodigo(1L);
			if(email != null) {
				JavaMailSender mailSender = configurarEmail(email);
				MimeMessage mimeMessage = mailSender.createMimeMessage();
				MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

				helper.setFrom(email.getEmaEmail());
				helper.setTo(email.getEmaEmail());
				helper.setReplyTo(enviarEmail.getEvmDestinatario());
				helper.setSubject(enviarEmail.getEvmAssunto());
				helper.setText(enviarEmail.getEvmConteudo(), true);

				mailSender.send(mimeMessage);
				enviarEmail.setEvmEnviado(true);
				enviarEmail.setEvmDataEnvio(new Date());
				salvar(enviarEmail);
			}
		} catch (Exception e) {
			enviarEmail.setEvmEnviado(Boolean.FALSE);
			salvar(enviarEmail);
			e.printStackTrace();
		}
	}

	private JavaMailSender configurarEmail(EmailEntity email) {
		JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

		mailSender.setHost(email.getEmaHost());
		mailSender.setPort(Integer.parseInt(email.getEmaPort()));
		mailSender.setUsername(email.getEmaEmail());
		mailSender.setPassword(email.getEmaSenha());

		Properties props = mailSender.getJavaMailProperties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", email.getEmaStarttls() != null ? email.getEmaStarttls().toString() : "false" );
		props.put("mail.smtp.ssl.enable", email.getEmaSsl() != null ? email.getEmaSsl().toString() : "true");
		props.put("mail.smtp.ssl.trust", email.getEmaHost());

		return mailSender;
	}

	public List<EnviarEmailEntity> getAllEmailNaoEnviado() {
		return dao.getAllEmailNaoEnviado();
	}

	@Scheduled(fixedRate = 60000)
	public void enviaEmailAutomatico() {
		List<EnviarEmailEntity> listaEnviarEmail = getAllEmailNaoEnviado();
		if(!listaEnviarEmail.isEmpty()) {
			listaEnviarEmail.parallelStream().forEach(this::enviarEmail);
		}
	}

	public void esqueceuSenha(String email) {
		UsuarioEntity usuario = Optional.ofNullable(usuarioEmailService.getByPorEmaEmail(email))
										.map(UsuarioEmailEntity::getUsuario)
										.orElse(null);
		Optional.ofNullable(usuario)
				.orElseThrow(() -> new IllegalStateException("Usuário não encontrado"));

		EnviarEmailEntity emails = new EnviarEmailEntity();
		ContatoEntity contato = contatoService.getPrincipalPorEmpCodigo(usuario.getEmpresa().getEmpCodigo());
		emails.setEvmAssunto("Recuperar senha");
		emails.setEvmDestinatario(email);
		emails.setEvmEnviado(Boolean.FALSE);
		String logo = Base64.getEncoder().encodeToString(usuario.getEmpresa().getEmpLogo());
		String url = "";
		try {
			url = URL_RECUPERAR_SENHA + Util.encode(usuario.getUsrCodigo().toString(), 60000L);
		} catch (Exception e) {
			e.printStackTrace();
		}
		String corpo = "";

		corpo +="<html lang='pt-br'>";
		corpo +="<body>";
		corpo +="<div>";
		corpo +="<span style='margin-left: 25%'><img src='data:image/png;base64,"+logo+"'width='120' height='41'></span>";
		corpo +="</div>";
		corpo +="<br/>";
		corpo +="Olá: &nbsp <strong>"+ usuario.getUsrNome() +"</strong><br/>";
		corpo +="<br/>";
		corpo +="&nbsp &nbsp Recebemos uma solicitação para restaurar sua senha de acesso em nosso site,";
		corpo +="se você reconhece essa ação, você pode prosseguir:<br/>";
		corpo +="<br/>";
		corpo +="&nbsp &nbsp Para alterar sua senha, clique aqui:";
		corpo +="<br/>";
		corpo +="<br/>";
		corpo +="<a style=' padding: 5px; background-color: red; color:#ffffff; border-radius: 10px; cursor:pointer; text-decoration: none' href='"+url+"'>Trocar Senha</a><br/>";
		corpo +="<br/>";
		corpo +="Anteciosamente;<br/>";
		corpo +="<br/>";
		corpo +="<span>&nbsp &nbsp <a style='cursor:pointer;' href='http://localhost:4200/inicio'>"+usuario.getEmpresa().getEmpRazaoSocial()+"</a></span><br/>";
		corpo +="<span>&nbsp &nbsp Contato:&nbsp "+ email +" </span><br/>";
		corpo +="<span>&nbsp &nbsp Fone:&nbsp "+ contato.getCntTelefone() +"</span><br/>";
		corpo +="</body>";
		corpo += "</html>";
		emails.setEvmData(new Date());
		emails.setEvmConteudo(corpo);
		emails.setEmpresa(usuario.getEmpresa());
		emails = salvar(emails);
		enviarEmail(emails);
	}

	public void enviaEmailExterno(EnviaEmailExternoDTO enviaEmailExterno) {
		try {
			JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

			mailSender.setHost(enviaEmailExterno.getEmaHost());
			mailSender.setPort(Integer.parseInt(enviaEmailExterno.getEmaPort()));
			mailSender.setUsername(enviaEmailExterno.getEmaEmail());
			mailSender.setPassword(enviaEmailExterno.getEmaSenha());

			Properties props = mailSender.getJavaMailProperties();
			props.put("mail.smtp.auth", "true");
			props.put("mail.smtp.starttls.enable", enviaEmailExterno.getEmaStarttls());
			props.put("mail.smtp.ssl.enable", enviaEmailExterno.getEmaSsl());
			props.put("mail.smtp.ssl.trust", enviaEmailExterno.getEmaHost());

			MimeMessage mimeMessage = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

			helper.setFrom(enviaEmailExterno.getEmaEmail());
			helper.setTo(enviaEmailExterno.getEmaEmail());
			helper.setReplyTo(enviaEmailExterno.getEvmDestinatario());
			helper.setSubject(enviaEmailExterno.getEvmAssunto());
			helper.setText(enviaEmailExterno.getEvmConteudo(), true);

			mailSender.send(mimeMessage);
		}catch (Exception e){
			e.printStackTrace();
		}
	}
}
