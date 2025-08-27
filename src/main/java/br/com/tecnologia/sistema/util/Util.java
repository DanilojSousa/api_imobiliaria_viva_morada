package br.com.tecnologia.sistema.util;

import br.com.tecnologia.sistema.acesso.model.UsuarioEntity;
import net.coobird.thumbnailator.Thumbnails;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class Util {
	
   	private static final String SECRET_KEY = "BR_COM_CONTROLES";
   	public static final Path CACHE_DIR = Path.of("src/main/resources/static/cache");
	
	//encriptar
   	public static String encrypt(String password) {
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-512");
			byte[] hash = md.digest(password.getBytes());
			StringBuilder sb = new StringBuilder();
			for (byte b : hash) {
				sb.append(String.format("%02x", b));
			}
			return sb.toString();
		} catch (NoSuchAlgorithmException e) {
			throw new RuntimeException("Erro ao criptografar senha", e);
		}
	}

	public static String encode(String text, Long time) throws Exception {
		Long currentTimeMillis = System.currentTimeMillis();
		long expirationTimeMillis = currentTimeMillis + time;
		String formattedTime = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date(expirationTimeMillis));
		String token = text +"_"+formattedTime;
		SecretKeySpec secretKeySpec = new SecretKeySpec(SECRET_KEY.getBytes("UTF-8"), "AES");
		Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
		cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec);
		byte[] encryptedBytes = cipher.doFinal(token.getBytes("UTF-8"));
		return Base64.getUrlEncoder().withoutPadding().encodeToString(encryptedBytes);
	}

	public static String decode(String encodedText) throws Exception {
		byte[] decodedBytes = Base64.getDecoder().decode(encodedText);
		SecretKeySpec secretKeySpec = new SecretKeySpec(SECRET_KEY.getBytes("UTF-8"), "AES");
		Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
		cipher.init(Cipher.DECRYPT_MODE, secretKeySpec);
		byte[] decryptedBytes = cipher.doFinal(decodedBytes);
		String decryptedTextWithTime = new String(decryptedBytes, "UTF-8");
		String[] parts = decryptedTextWithTime.toString().split("_");
		if (parts.length != 2) {
			throw new Exception("Texto inválido");
		}
		String formattedTime = parts[1];
		String decryptedText = parts[0];
		Date date = new SimpleDateFormat("yyyyMMddHHmmss").parse(formattedTime);
		long timeInMillis = date.getTime();
		long currentTimeInMillis = System.currentTimeMillis();
		if (currentTimeInMillis - timeInMillis > timeInMillis) {
			throw new Exception("Texto expirado");
		}
		return decryptedText;
	}
	    
	public static String encodeBase64(byte[] bytes) {
		return Base64.getEncoder().encodeToString(bytes);
	}

	public static byte[] decodeBase64(String base64String) {
	        return Base64.getDecoder().decode(base64String);
	    }

	public static UsuarioEntity getUsuarioLogado() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null || !auth.isAuthenticated()) {
			return null;
		}
		Object principal = auth.getPrincipal();
		if (principal instanceof UsuarioEntity) {
			return (UsuarioEntity) principal;
		}
		return null;
	}

	public static ResponseEntity<ByteArrayResource> formataImagem(byte[] imagem, String descricao, Long codigo, int width, int height){
		try {
			if (imagem == null || imagem.length == 0) {
				// Garante que não vai tentar converter nada inválido
				return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			}

			String formato = detectarFormato(imagem); // "png" ou "jpg"

			// Se não pediu redimensionamento, devolve a original
			if (width <= 0 || height <= 0) {
				return criarResponse(imagem, codigo, formato, descricao);
			}

			// Gera o caminho do cache
			Path cacheFile = CACHE_DIR.resolve(
					descricao + "_" + codigo + "_" + width + "x" + height + "." + formato);

			// Se já existir no cache, retorna direto
			if (Files.exists(cacheFile)) {
				return criarResponse(Files.readAllBytes(cacheFile), codigo, formato, descricao);
			}

			// Cria diretório do cache, se não existir
			Files.createDirectories(CACHE_DIR);

			// Redimensiona com Thumbnailator
			ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
			Thumbnails.of(new ByteArrayInputStream(imagem))
					.size(width, height)
					.keepAspectRatio(true)
					.outputFormat(formato)
					.toOutputStream(outputStream);

			byte[] imagemFinal = outputStream.toByteArray();

			// Salva no cache
			Files.write(cacheFile, imagemFinal);

			return criarResponse(imagemFinal, codigo, formato, descricao);

		} catch (Exception e) {
			// Em caso de erro, não tenta devolver JSON — apenas 404
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}

	private static ResponseEntity<ByteArrayResource> criarResponse(byte[] imagem, Long id, String formato, String descricao) {
		ByteArrayResource resource = new ByteArrayResource(imagem);
		MediaType mediaType = formato.equals("png") ? MediaType.IMAGE_PNG : MediaType.IMAGE_JPEG;
		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + descricao + "_" + id + "." + formato + "\"")
				.contentType(mediaType)
				.body(resource);
	}

	private static String detectarFormato(byte[] bytes) {
		if (bytes.length > 4 && bytes[0] == (byte) 0x89 && bytes[1] == 0x50 &&
				bytes[2] == 0x4E && bytes[3] == 0x47) {
			return "png";
		}
		if (bytes.length > 2 && bytes[0] == (byte) 0xFF && bytes[1] == (byte) 0xD8) {
			return "jpg";
		}
		return "png"; // fallback
	}
}
