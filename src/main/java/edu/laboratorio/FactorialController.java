
package edu.laboratorio;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST para realizar cálculos factoriales.
 */
@RestController
@RequestMapping("/api/factorial")
public class FactorialController {

    private final FactorialService factorialService;

    public FactorialController(FactorialService factorialService) {
        this.factorialService = factorialService;
    }

    @GetMapping("/{numero}")
    public FactorialResponse calcular(@PathVariable("numero") int numero) {

        FactorialService.ResultadoFactorial resultado =
                factorialService.calcular(numero);

        return FactorialResponse.desdeResultado(resultado);
    }
}
