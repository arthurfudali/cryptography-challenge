package fudali.arthur.cryptographychallenge.interfaces;

public interface CryptoService {
    String encrypt(String plainText);

    String decrypt(String cipherText);
}
