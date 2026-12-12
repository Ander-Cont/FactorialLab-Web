const form = document.getElementById("calculator-form");
const numberInput = document.getElementById("number-input");
const calculateButton = document.getElementById("calculate-button");

const feedback = document.getElementById("feedback");

const iterativeResult = document.getElementById("iterative-result");
const recursiveResult = document.getElementById("recursive-result");
const functionalResult = document.getElementById("functional-result");

function showFeedback(message, type = "") {
    feedback.textContent = message;
    feedback.className = "feedback";

    if (type) {
        feedback.classList.add(type);
    }
}

function clearResults() {
    iterativeResult.textContent = "—";
    recursiveResult.textContent = "—";
    functionalResult.textContent = "—";
}

form.addEventListener("submit", async (event) => {
    event.preventDefault();

    const numero = numberInput.valueAsNumber;

    if (
        numberInput.value.trim() === "" ||
        !Number.isInteger(numero) ||
        numero < 0 ||
        numero > 20
    ) {
        clearResults();
        showFeedback(
            "Ingresa un número entero entre 0 y 20.",
            "error"
        );
        numberInput.focus();
        return;
    }

    calculateButton.disabled = true;
    calculateButton.textContent = "Calculando...";
    showFeedback("Consultando los tres algoritmos...");

    try {
        const response = await fetch(`/api/factorial/${numero}`);

        const data = await response.json();

        if (!response.ok) {
            throw new Error(
                data.message || "No se pudo realizar el cálculo."
            );
        }

        iterativeResult.textContent = data.iterativo;
        recursiveResult.textContent = data.recursivo;
        functionalResult.textContent = data.funcional;

        showFeedback(
            `¡Cálculo completado! Los tres algoritmos obtuvieron ${numero}! correctamente.`,
            "success"
        );

    } catch (error) {
        clearResults();

        showFeedback(
            error.message || "No se pudo conectar con el servidor.",
            "error"
        );

    } finally {
        calculateButton.disabled = false;
        calculateButton.innerHTML =
            'Calcular factorial <span aria-hidden="true">→</span>';
    }
});
