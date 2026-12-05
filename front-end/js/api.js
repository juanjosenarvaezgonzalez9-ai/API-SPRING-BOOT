const API_URL = "http://localhost:8080";

async function hacerPeticion(ruta, opciones = {}) {
    let respuesta;
    try {
        respuesta = await fetch(`${API_URL}${ruta}`, {
            headers: {
                "Content-Type": "application/json",
                ...(opciones.headers || {}),
            },
            ...opciones,
        });
    } catch (err) {
        const error = new Error("No se pudo conectar con el servidor en http://localhost:8080");
        error.status = 0;
        throw error;
    }

    const tipo = respuesta.headers.get("content-type") || "";
    const datos = tipo.includes("application/json")
        ? await respuesta.json().catch(() => null)
        : await respuesta.text().catch(() => null);

    if (!respuesta.ok) {
        const msg = (datos && datos.message) || `Error HTTP ${respuesta.status}`;
        const error = new Error(msg);
        error.status = respuesta.status;
        error.fieldErrors = (datos && datos.fieldErrors) || {};
        throw error;
    }

    return datos;
}

const api = {
    health: () => hacerPeticion("/health"),

    aprendices: {
        listar: () => hacerPeticion("/api/aprendices"),
        obtener: (id) => hacerPeticion(`/api/aprendices/${id}`),
        buscar: (texto) => hacerPeticion(`/api/aprendices/buscar?texto=${encodeURIComponent(texto)}`),
        crear: (body) => hacerPeticion("/api/aprendices", { method: "POST", body: JSON.stringify(body) }),
        actualizar: (id, body) => hacerPeticion(`/api/aprendices/${id}`, { method: "PUT", body: JSON.stringify(body) }),
        eliminar: (id) => hacerPeticion(`/api/aprendices/${id}`, { method: "DELETE" }),
    },

    programas: {
        listar: () => hacerPeticion("/api/programas"),
        obtener: (id) => hacerPeticion(`/api/programas/${id}`),
        buscar: (texto) => hacerPeticion(`/api/programas/buscar?texto=${encodeURIComponent(texto)}`),
        crear: (body) => hacerPeticion("/api/programas", { method: "POST", body: JSON.stringify(body) }),
        actualizar: (id, body) => hacerPeticion(`/api/programas/${id}`, { method: "PUT", body: JSON.stringify(body) }),
        eliminar: (id) => hacerPeticion(`/api/programas/${id}`, { method: "DELETE" }),
    },
};
