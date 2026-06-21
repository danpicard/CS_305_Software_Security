package com.snhu.sslserver;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SslServerApplication {
	public static void main(String[] args) {
		SpringApplication.run(SslServerApplication.class, args);
	}
	
	/**
	 * Generates a SHA-256 checksum for a static string.
	 *
	 * @return the original data and its hexadecimal SHA-256 checksum
	 * @throws NoSuchAlgorithmException if SHA-256 is unavailable
	 */
	@GetMapping("/hash")
	public String getHash() throws NoSuchAlgorithmException {
		String data = "Daniel Picard";
		MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
		byte[] hash = messageDigest.digest(data.getBytes(StandardCharsets.UTF_8));
		String checksum = bytesToHex(hash);
		return "<p>Data: " + data + "</p>"
				+ "<p>SHA-256 Checksum: " + checksum + "</p>";
	}
	
	/**
	 * Converts a byte array into its hexadecimal string representation.
	 *
	 * @param bytes the byte array to convert
	 * @return the hexadecimal representation of the byte array
	 */
	private static String bytesToHex(byte[] bytes) {
		StringBuilder hexString = new StringBuilder(bytes.length * 2);
		for (byte currentByte : bytes) {
			hexString.append(String.format("%02x", currentByte & 0xff));
		}
		return hexString.toString();
	}
}
