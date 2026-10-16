package com.br.elovital_backend.exception;

import java.time.LocalDateTime;

public record ErroResponse (
        int status,
        String erro,
        String message,
        LocalDateTime timestamp
) {
}
