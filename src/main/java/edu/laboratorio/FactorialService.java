
package edu.laboratorio;

import java.util.stream.LongStream;

import org.springframework.stereotype.Service;

/**
 * Servicio que calcula factoriales mediante tres algoritmos.
 */
@Service
public class FactorialService {

    public ResultadoFactorial calcular(int numero) {
        validarNumero(numero);

        long iterativo = calcularIterativo(numero);
        long recursivo = calcularRecursivo(numero);
        long funcional = calcularFuncional(numero);

        return new ResultadoFactorial(
                numero,
                iterativo,
                recursivo,
                funcional
        );
    }

    private long calcularIterativo(int numero) {
        long resultado = 1;

        for (int i = 2; i <= numero; i++) {
            resultado *= i;
        }

        return resultado;
    }

    private long calcularRecursivo(int numero) {
        if (numero <= 1) {
            return 1;
        }

        return numero * calcularRecursivo(numero - 1);
    }

    private long calcularFuncional(int numero) {
        return LongStream.rangeClosed(1, numero)
                .reduce(1L, (a, b) -> a * b);
    }

    private void validarNumero(int numero) {
        if (numero < 0 || numero > 20) {
            throw new IllegalArgumentException(
                    "El número debe estar entre 0 y 20"
            );
        }
    }

    public record ResultadoFactorial(
            int numero,
            long iterativo,
            long recursivo,
            long funcional
    ) {}
}
