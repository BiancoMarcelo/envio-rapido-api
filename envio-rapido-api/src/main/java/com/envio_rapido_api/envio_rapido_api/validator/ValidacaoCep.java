package com.envio_rapido_api.envio_rapido_api.validator;

import com.envio_rapido_api.envio_rapido_api.exception.RequisicaoInvalidaException;
import org.springframework.stereotype.Component;

@Component
public class ValidacaoCep {

    private static final String CEP_PATTERN = "^\\d{5}-?\\d{3}$";

    public boolean eValido(String cep) {
        if (cep == null || cep.isBlank()) {
            return false;
        } else {
            String cepLimpo = limpar(cep);
            return cepLimpo.matches("\\d{8}");
        }
    }

    public String limpar(String cep) {
        return cep != null ? cep.replaceAll("[^0-9]", "") : "";
    }

    public void validarOuLancarExcecao(String cep, String nomeCampo) {
        if (!eValido(cep)) {
            throw new RequisicaoInvalidaException(
                    "CEP inválido"
            );
        }
    }
}
