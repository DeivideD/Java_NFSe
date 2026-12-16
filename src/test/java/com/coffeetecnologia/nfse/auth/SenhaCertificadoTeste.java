package com.coffeetecnologia.nfse.auth;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Senha do certificado usado nos testes manuais. Nunca escreva a senha no código: este repositório
 * é público. Lê a variável NFSE_CERT_SENHA ou, se ela não existir, o arquivo indicado em
 * NFSE_CERT_SENHA_ARQUIVO (padrão ~/.config/apollo-mobit/coffee-pfx.pass).
 */
final class SenhaCertificadoTeste {

  private SenhaCertificadoTeste() {}

  static String ler() {
    String senha = System.getenv("NFSE_CERT_SENHA");
    if (senha != null && !senha.isBlank()) return senha;
    String arquivo = System.getenv().getOrDefault("NFSE_CERT_SENHA_ARQUIVO",
        System.getProperty("user.home") + "/.config/apollo-mobit/coffee-pfx.pass");
    try {
      return Files.readString(Path.of(arquivo)).strip();
    } catch (IOException e) {
      throw new UncheckedIOException("Defina NFSE_CERT_SENHA ou crie " + arquivo, e);
    }
  }
}
