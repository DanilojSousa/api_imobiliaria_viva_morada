package br.com.tecnologia.sistema.acesso.repository;

import br.com.tecnologia.sistema.acesso.dto.UsuarioDTO;
import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

	UserDetails findByUsrCodigo(Long usrCodigo);
	UserDetails findByUsrLogin(String usrLogin);
	UserDetails findByUsrCpf(String usrCpf);
	UserDetails findByUsrPassword(String usrPassword);
	@Query(" SELECT u FROM UsuarioEntity u WHERE u.usrDelete = false AND u.situacao.stcCodigo = 1 ")
	Page<UsuarioEntity> getAllAtivos(Pageable page);

	@Query(" SELECT new br.com.tecnologia.sistema.acesso.dto.UsuarioDTO(u)" +
			" FROM UsuarioEntity u WHERE u.usrCodigo = :usrCodigo AND u.usrDelete = false  AND u.situacao.stcCodigo = 1 ")
	Optional<UsuarioDTO> getByIdDto(Long usrCodigo);

	@Query(" SELECT new br.com.tecnologia.sistema.acesso.dto.UsuarioDTO(u, ue, uc, um)" +
			" FROM UsuarioEntity u " +
			" LEFT JOIN UsuarioEnderecoEntity ue ON ue.usuario.usrCodigo = u.usrCodigo " +
			" LEFT JOIN UsuarioContatoEntity uc ON uc.usuario.usrCodigo = u.usrCodigo " +
			" LEFT JOIN UsuarioEmailEntity um ON um.usuario.usrCodigo = u.usrCodigo " +
			" WHERE u.usrCodigo = :usrCodigo ")
	Optional<UsuarioDTO> getByIdDtoGeral(Long usrCodigo);

	@Query(" SELECT u FROM UsuarioEntity u " +
			" INNER JOIN UsuarioEmailEntity um ON um.usuario.usrCodigo = u.usrCodigo " +
			" WHERE um.email.emaEmail = :emaEmail " +
			" AND u.usrDelete = false  " +
			" AND u.situacao.stcCodigo = 1 ")
	UsuarioEntity getByUsuarioPorEmaEmail(String emaEmail);

	@Query(" SELECT u FROM UsuarioEntity u " +
			" INNER JOIN UsuarioEmailEntity um ON um.usuario.usrCodigo = u.usrCodigo " +
			" WHERE (u.usrCpf = :cpfEmail or um.email.emaEmail = :cpfEmail) " +
			" AND u.usrDelete = false  " +
			" AND u.situacao.stcCodigo = 1 ")
	Optional<UsuarioEntity> getByCpfOrEmail(String cpfEmail);

	@Query("SELECT new br.com.tecnologia.sistema.acesso.dto.UsuarioDTO(u)" +
			" FROM UsuarioEntity u " +
			" WHERE u.usrCodigo > 0 order by u.usrCodigo asc ")
    Page<UsuarioDTO> getAllPaginado(Pageable pageable);

	@Query("SELECT new br.com.tecnologia.sistema.acesso.dto.UsuarioDTO(u)" +
			" FROM UsuarioEntity u " +
			" WHERE (:usrCodigo IS NOT NULL AND u.usrCodigo = :usrCodigo )" +
			" order by u.usrCodigo asc ")
	Page<UsuarioDTO> getAllPaginado(Pageable pageable, Long usrCodigo);

	@Query("SELECT new br.com.tecnologia.sistema.acesso.dto.UsuarioDTO(u)" +
			" FROM UsuarioEntity u " +
			" WHERE (:usrNome IS NOT NULL AND lower(u.usrNome) like concat('%',lower(:usrNome),'%')) "+
			"order by u.usrCodigo asc ")
	Page<UsuarioDTO> getAllPaginado(Pageable pageable, String usrNome);

	@Query("SELECT new br.com.tecnologia.sistema.acesso.dto.UsuarioDTO(u)" +
			" FROM UsuarioEntity u " +
			" WHERE u.usrCodigo > 0 order by u.usrNome asc ")
	List<UsuarioDTO> getAll();

	@Query(" SELECT new br.com.tecnologia.sistema.acesso.dto.UsuarioDTO(u, ue, uc, um)" +
			" FROM UsuarioEntity u " +
			" LEFT JOIN UsuarioEnderecoEntity ue ON ue.usuario.usrCodigo = u.usrCodigo " +
			" LEFT JOIN UsuarioContatoEntity uc ON uc.usuario.usrCodigo = u.usrCodigo " +
			" LEFT JOIN UsuarioEmailEntity um ON um.usuario.usrCodigo = u.usrCodigo " +
			" WHERE u.usrCodigo = :usrCodigo AND u.usrDelete = false ")
	Optional<UsuarioDTO> getByIdDtoSalvo(Long usrCodigo);

	@Query(" SELECT u.usrImagem" +
			" FROM UsuarioEntity u " +
			" WHERE u.usrCodigo = :usrCodigo AND u.usrDelete = false ")
    byte[] getByImagem(Long usrCodigo);

	@Query("SELECT u.usrImagem " +
			" FROM UsuarioEntity u " +
			" WHERE u.usrCodigo = :usrCodigo ")
    byte[] getImagemPorUsrCodigo(Long usrCodigo);

}
