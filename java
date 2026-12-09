const formProduto = document.getElementById("formProduto");
const campoProduto = document.getElementById("produto");
const campoPreco = document.getElementById("preco");
const campoQuantidade = document.getElementById("quantidade");
const erro = document.getElementById("erro");
const lista = document.getElementById("lista");
const vazio = document.getElementById("vazio");
const totalTexto = document.getElementById("total");
const btnLimpar = document.getElementById("btnLimpar");

// Lista de produtos do carrinho
let carrinho = [];

// Formata número como moeda brasileira (ex.: R$ 12,50)
function formatarMoeda(valor) {
    return valor.toLocaleString("pt-BR", { style: "currency", currency: "BRL" });
}

// Carrega o carrinho salvo no navegador
function carregar() {
    try {
        const salvo = localStorage.getItem("carrinho");
        if (salvo) carrinho = JSON.parse(salvo);
    } catch (e) {
        carrinho = [];
    }
}

// Salva o carrinho no navegador
function salvar() {
    try {
        localStorage.setItem("carrinho", JSON.stringify(carrinho));
    } catch (e) {}
}

// Desenha a lista e o total na tela
function atualizarTela() {
    lista.innerHTML = "";
    let total = 0;

    for (let i = 0; i < carrinho.length; i++) {
        const item = carrinho[i];
        const subtotal = item.preco * item.quantidade;
        total += subtotal;

        const li = document.createElement("li");
        li.className = "item";

        const info = document.createElement("div");
        info.className = "item-info";

        const nome = document.createElement("div");
        nome.className = "item-nome";
        nome.textContent = item.nome;

        const detalhe = document.createElement("div");
        detalhe.className = "item-detalhe";
        detalhe.textContent = item.quantidade + " x " + formatarMoeda(item.preco);

        info.appendChild(nome);
        info.appendChild(detalhe);

        const valor = document.createElement("div");
        valor.className = "item-subtotal";
        valor.textContent = formatarMoeda(subtotal);

        const botao = document.createElement("button");
        botao.type = "button";
        botao.className = "btn-remover";
        botao.textContent = "Remover";
        botao.addEventListener("click", function () {
            removerItem(i);
        });

        li.appendChild(info);
        li.appendChild(valor);
        li.appendChild(botao);
        lista.appendChild(li);
    }

    vazio.hidden = carrinho.length > 0;
    totalTexto.textContent = formatarMoeda(total);
}

function adicionarItem(evento) {
    evento.preventDefault();
    erro.textContent = "";

    const nome = campoProduto.value.trim();
    const preco = parseFloat(campoPreco.value);
    const quantidade = parseInt(campoQuantidade.value, 10);

    // Validações
    if (nome === "") {
        erro.textContent = "Erro: informe o nome do produto.";
        return;
    }
    if (isNaN(preco) || preco <= 0) {
        erro.textContent = "Erro: informe um preço maior que zero.";
        return;
    }
    if (isNaN(quantidade) || quantidade < 1) {
        erro.textContent = "Erro: a quantidade deve ser no mínimo 1.";
        return;
    }

    carrinho.push({ nome: nome, preco: preco, quantidade: quantidade });
    salvar();
    atualizarTela();

    formProduto.reset();
    campoQuantidade.value = 1;
    campoProduto.focus();
}

function removerItem(posicao) {
    carrinho.splice(posicao, 1);
    salvar();
    atualizarTela();
}

function limparCarrinho() {
    carrinho = [];
    salvar();
    atualizarTela();
    erro.textContent = "";
}

formProduto.addEventListener("submit", adicionarItem);
btnLimpar.addEventListener("click", limparCarrinho);

carregar();
atualizarTela();
