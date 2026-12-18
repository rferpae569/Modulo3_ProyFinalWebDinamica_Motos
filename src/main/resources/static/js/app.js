document.addEventListener("DOMContentLoaded", () => {
    const inputBuscador = document.getElementById("input-buscador");
    const btnLimpiar = document.getElementById("btn-limpiar");

    if (btnLimpiar && inputBuscador) {
        btnLimpiar.addEventListener("click", () => {
            inputBuscador.value = "";
            window.location.href = "/";
        });
    }

    const btnCompartir = document.getElementById("btn-compartir");
    const mensajeCopiado = document.getElementById("mensaje-copiado");

    if (btnCompartir && navigator.clipboard) {
        btnCompartir.addEventListener("click", async () => {
            try {
                await navigator.clipboard.writeText(window.location.href);
                if (mensajeCopiado) {
                    mensajeCopiado.textContent = "Enlace copiado al portapapeles";
                }
            } catch {
                if (mensajeCopiado) {
                    mensajeCopiado.textContent = "No se pudo copiar automáticamente";
                }
            }
        });
    }
});