const API = "http://localhost:8080/treinos";

async function listarTreinos() {
    const resposta = await fetch(API);
    const treinos = await resposta.json();

    const lista = document.getElementById("lista");
    lista.innerHTML = "";

    treinos.forEach(t => {
        const li = document.createElement("li");
        li.innerHTML = `
            ${t.nome} - ${t.nivel}
            <button onclick="deletarTreino(${t.id})">Excluir</button>
        `;
        lista.appendChild(li);
    });
}

async function salvarTreino() {
    const nome = document.getElementById("nome").value;
    const descricao = document.getElementById("descricao").value;
    const nivel = document.getElementById("nivel").value;

    if (!nome || !nivel) {
        alert("Nome e nível são obrigatórios");
        return;
    }

    const treino = { nome, descricao, nivel };

    await fetch(API, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(treino)
    });

    limparFormulario();
    listarTreinos();
}

async function deletarTreino(id) {
    await fetch(`${API}/${id}`, { method: "DELETE" });
    listarTreinos();
}

function limparFormulario() {
    document.getElementById("nome").value = "";
    document.getElementById("descricao").value = "";
    document.getElementById("nivel").value = "";
}

listarTreinos();
