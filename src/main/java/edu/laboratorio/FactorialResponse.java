
package edu.laboratorio;

/**
 * Representa la respuesta JSON de la API.
 * Los resultados se envían como texto para conservar
 * exactamente los valores de factorial.
 */
public record FactorialResponse(
        int numero,
        String iterativo,
        String recursivo,
        String funcional
) {

    public static FactorialResponse desdeResultado(
            FactorialService.ResultadoFactorial resultado) {

        return new FactorialResponse(
                resultado.numero(),
                String.valueOf(resultado.iterativo()),
                String.valueOf(resultado.recursivo()),
                String.valueOf(resultado.funcional())
        );
    }
}
