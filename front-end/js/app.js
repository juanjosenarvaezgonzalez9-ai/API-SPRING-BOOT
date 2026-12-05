const estadoApi = document.getElementById("estadoApi");
const btnHealth = document.getElementById("btnHealth");
const mensaje = document.getElementById("mensaje");

const tabAprendices = document.getElementById("tabAprendices");
const tabProgramas = document.getElementById("tabProgramas");
const seccionAprendices = document.getElementById("seccionAprendices");
const seccionProgramas = document.getElementById("seccionProgramas");

const formAprendiz = document.getElementById("formAprendiz");
const tituloFormAprendiz = document.getElementById("tituloFormAprendiz");
const btnCancelarAprendiz = document.getElementById("btnCancelarAprendiz");
const formBuscarAprendiz = document.getElementById("formBuscarAprendiz");
const textoBuscarAprendiz = document.getElementById("textoBuscarAprendiz");
const btnVerTodosAprendices = document.getElementById("btnVerTodosAprendices");
const tbodyAprendices = document.getElementById("tbodyAprendices");

const formPrograma = document.getElementById("formPrograma");
const tituloFormPrograma = document.getElementById("tituloFormPrograma");
const btnCancelarPrograma = document.getElementById("btnCancelarPrograma");
const formBuscarPrograma = document.getElementById("formBuscarPrograma");
const textoBuscarPrograma = document.getElementById("textoBuscarPrograma");
const btnVerTodosProgramas = document.getElementById("btnVerTodosProgramas");
const tbodyProgramas = document.getElementById("tbodyProgramas");

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "mensaje " + tipo;
}

function mostrarErrorApi(err) {
    let texto = err.message || "Error al comunicarse con el servidor";
    if (err.fieldErrors && Object.keys(err.fieldErrors).length > 0) {
        const detalle = Object.values(err.fieldErrors).join(" | ");
        texto += ": " + detalle;
    }
    mostrarMensaje(texto, "error");
}

function limpiarMensaje() {
    mensaje.className = "mensaje oculto";
    mensaje.textContent = "";
}

async function verificarServidor(avisar) {
    try {
        const res = await api.health();
        estadoApi.textContent = "Servidor: " + res.status + " | BD: " + res.database;
        if (avisar) {
            mostrarMensaje("Servidor activo (" + res.status + ") y conectado a PostgreSQL", "ok");
        }
    } catch (err) {
        estadoApi.textContent = "Servidor desconectado";
        mostrarErrorApi(err);
    }
}

// --- Aprendices ---
async function cargarAprendices(texto = "") {
    try {
        const datos = texto.trim()
            ? await api.aprendices.buscar(texto.trim())
            : await api.aprendices.listar();

        if (datos.length === 0) {
            tbodyAprendices.innerHTML = '<tr><td colspan="9" class="centrado">No se encontraron aprendices</td></tr>';
            return;
        }

        tbodyAprendices.innerHTML = datos.map(a => `
            <tr>
                <td>${a.id}</td>
                <td>${a.documento}</td>
                <td>${a.nombres} ${a.apellidos}</td>
                <td>${a.correo}</td>
                <td>${a.telefono}</td>
                <td>${a.fechaNacimiento}</td>
                <td>${a.ciudad}</td>
                <td>${a.estado}</td>
                <td>
                    <div class="acciones-tabla">
                        <button type="button" class="btn-editar" onclick="cargarEnFormularioAprendiz(${a.id})">Editar</button>
                        <button type="button" class="btn-eliminar" onclick="borrarAprendiz(${a.id})">Eliminar</button>
                    </div>
                </td>
            </tr>
        `).join("");
    } catch (err) {
        tbodyAprendices.innerHTML = '<tr><td colspan="9" class="centrado">Error al cargar aprendices</td></tr>';
        mostrarErrorApi(err);
    }
}

async function guardarAprendiz(e) {
    e.preventDefault();
    limpiarMensaje();

    const id = document.getElementById("aprendizId").value;
    const aprendiz = {
        documento: document.getElementById("documento").value.trim(),
        nombres: document.getElementById("nombres").value.trim(),
        apellidos: document.getElementById("apellidos").value.trim(),
        correo: document.getElementById("correo").value.trim(),
        telefono: document.getElementById("telefono").value.trim(),
        fechaNacimiento: document.getElementById("fechaNacimiento").value,
        ciudad: document.getElementById("ciudad").value.trim(),
        estado: document.getElementById("estadoAprendiz").value
    };

    try {
        if (id) {
            await api.aprendices.actualizar(id, aprendiz);
            mostrarMensaje("Aprendiz actualizado correctamente", "ok");
        } else {
            await api.aprendices.crear(aprendiz);
            mostrarMensaje("Aprendiz registrado correctamente", "ok");
        }
        resetFormAprendiz();
        textoBuscarAprendiz.value = "";
        cargarAprendices();
    } catch (err) {
        mostrarErrorApi(err);
    }
}

async function cargarEnFormularioAprendiz(id) {
    try {
        const a = await api.aprendices.obtener(id);
        document.getElementById("aprendizId").value = a.id;
        document.getElementById("documento").value = a.documento;
        document.getElementById("nombres").value = a.nombres;
        document.getElementById("apellidos").value = a.apellidos;
        document.getElementById("correo").value = a.correo;
        document.getElementById("telefono").value = a.telefono;
        document.getElementById("fechaNacimiento").value = a.fechaNacimiento;
        document.getElementById("ciudad").value = a.ciudad;
        document.getElementById("estadoAprendiz").value = a.estado;

        tituloFormAprendiz.textContent = "Editando aprendiz #" + a.id;
        btnCancelarAprendiz.classList.remove("oculto");
        window.scrollTo({ top: 0, behavior: "smooth" });
    } catch (err) {
        mostrarErrorApi(err);
    }
}

async function borrarAprendiz(id) {
    if (!confirm("¿Seguro que deseas eliminar este aprendiz?")) return;
    try {
        await api.aprendices.eliminar(id);
        mostrarMensaje("Aprendiz eliminado", "ok");
        cargarAprendices(textoBuscarAprendiz.value);
    } catch (err) {
        mostrarErrorApi(err);
    }
}

function resetFormAprendiz() {
    formAprendiz.reset();
    document.getElementById("aprendizId").value = "";
    tituloFormAprendiz.textContent = "Registrar aprendiz";
    btnCancelarAprendiz.classList.add("oculto");
}

// --- Programas ---
async function cargarProgramas(texto = "") {
    try {
        const datos = texto.trim()
            ? await api.programas.buscar(texto.trim())
            : await api.programas.listar();

        if (datos.length === 0) {
            tbodyProgramas.innerHTML = '<tr><td colspan="7" class="centrado">No se encontraron programas</td></tr>';
            return;
        }

        tbodyProgramas.innerHTML = datos.map(p => `
            <tr>
                <td>${p.id}</td>
                <td>${p.codigo}</td>
                <td>${p.nombre}</td>
                <td>${p.nivel}</td>
                <td>${p.duracion} meses</td>
                <td>${p.estado}</td>
                <td>
                    <div class="acciones-tabla">
                        <button type="button" class="btn-editar" onclick="cargarEnFormularioPrograma(${p.id})">Editar</button>
                        <button type="button" class="btn-eliminar" onclick="borrarPrograma(${p.id})">Eliminar</button>
                    </div>
                </td>
            </tr>
        `).join("");
    } catch (err) {
        tbodyProgramas.innerHTML = '<tr><td colspan="7" class="centrado">Error al cargar programas</td></tr>';
        mostrarErrorApi(err);
    }
}

async function guardarPrograma(e) {
    e.preventDefault();
    limpiarMensaje();

    const id = document.getElementById("programaId").value;
    const programa = {
        nombre: document.getElementById("nombrePrograma").value.trim(),
        codigo: document.getElementById("codigoPrograma").value.trim(),
        nivel: document.getElementById("nivelPrograma").value,
        duracion: Number(document.getElementById("duracionPrograma").value),
        estado: document.getElementById("estadoPrograma").value
    };

    try {
        if (id) {
            await api.programas.actualizar(id, programa);
            mostrarMensaje("Programa actualizado correctamente", "ok");
        } else {
            await api.programas.crear(programa);
            mostrarMensaje("Programa registrado correctamente", "ok");
        }
        resetFormPrograma();
        textoBuscarPrograma.value = "";
        cargarProgramas();
    } catch (err) {
        mostrarErrorApi(err);
    }
}

async function cargarEnFormularioPrograma(id) {
    try {
        const p = await api.programas.obtener(id);
        document.getElementById("programaId").value = p.id;
        document.getElementById("nombrePrograma").value = p.nombre;
        document.getElementById("codigoPrograma").value = p.codigo;
        document.getElementById("nivelPrograma").value = p.nivel;
        document.getElementById("duracionPrograma").value = p.duracion;
        document.getElementById("estadoPrograma").value = p.estado;

        tituloFormPrograma.textContent = "Editando programa #" + p.id;
        btnCancelarPrograma.classList.remove("oculto");
        window.scrollTo({ top: 0, behavior: "smooth" });
    } catch (err) {
        mostrarErrorApi(err);
    }
}

async function borrarPrograma(id) {
    if (!confirm("¿Seguro que deseas eliminar este programa?")) return;
    try {
        await api.programas.eliminar(id);
        mostrarMensaje("Programa eliminado", "ok");
        cargarProgramas(textoBuscarPrograma.value);
    } catch (err) {
        mostrarErrorApi(err);
    }
}

function resetFormPrograma() {
    formPrograma.reset();
    document.getElementById("programaId").value = "";
    tituloFormPrograma.textContent = "Registrar programa";
    btnCancelarPrograma.classList.add("oculto");
}

// Eventos
btnHealth.addEventListener("click", () => verificarServidor(true));

tabAprendices.addEventListener("click", () => {
    tabAprendices.classList.add("activo");
    tabProgramas.classList.remove("activo");
    seccionAprendices.classList.remove("oculto");
    seccionProgramas.classList.add("oculto");
    limpiarMensaje();
});

tabProgramas.addEventListener("click", () => {
    tabProgramas.classList.add("activo");
    tabAprendices.classList.remove("activo");
    seccionProgramas.classList.remove("oculto");
    seccionAprendices.classList.add("oculto");
    limpiarMensaje();
});

formAprendiz.addEventListener("submit", guardarAprendiz);
btnCancelarAprendiz.addEventListener("click", resetFormAprendiz);
formBuscarAprendiz.addEventListener("submit", (e) => {
    e.preventDefault();
    cargarAprendices(textoBuscarAprendiz.value);
});
btnVerTodosAprendices.addEventListener("click", () => {
    textoBuscarAprendiz.value = "";
    cargarAprendices();
});

formPrograma.addEventListener("submit", guardarPrograma);
btnCancelarPrograma.addEventListener("click", resetFormPrograma);
formBuscarPrograma.addEventListener("submit", (e) => {
    e.preventDefault();
    cargarProgramas(textoBuscarPrograma.value);
});
btnVerTodosProgramas.addEventListener("click", () => {
    textoBuscarPrograma.value = "";
    cargarProgramas();
});

document.addEventListener("DOMContentLoaded", () => {
    verificarServidor(false);
    cargarAprendices();
    cargarProgramas();
});
