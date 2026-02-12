package fudali.arthur.cryptographychallenge.services;

import fudali.arthur.cryptographychallenge.interfaces.CryptoService;
import org.springframework.stereotype.Service;

@Service
public class AESCryptoService implements CryptoService {

    private static final String ALGORITHM = "AES";

    @Override
    public String encrypt(String plainText) {

    }

    @Override
    public String decrypt(String cyperText) {
    }
}
