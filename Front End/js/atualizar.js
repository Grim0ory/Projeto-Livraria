const url = new URLSearchParams(window.location.search);
const id = url.get("id");

const form = document.getElementById("formAutor");
const inputData = document.getElementById("dataNascimento");

const nome = document.getElementById("nome");
const nacionalidade = document.getElementById("nacionalidade");
const dataNascimento = document.getElementById("dataNascimento");

async function carregarAutor() {
    try{
        const resposta = await fetch (`http://localhost:8080/autores/${id}`);
        const autor = await resposta.json();

        nome.value = autor.nome;
        nacionalidade.value = autor.nacionalidade;
        dataNascimento.value = autor.dataNascimento;

    }catch(e){
        window.location.href  = "listar.html";
    }
    
}

carregarAutor();


inputData.addEventListener("input", ()=>{
    if(!validarData()){
        inputData.reportValidity();
    };
});

form.addEventListener("submit", (e)=>{
    e.preventDefault();
    if(!validarData()){
        inputData.reportValidity();
    }
    atualizarAutor();
})


function validarData(){
    const valor = inputData.value;

    if(!valor){
        inputData.setCustomValidity("");
        return false;
    }

    const ano = valor.split("-")[0];

    if (ano.length !== 4){
        inputData.setCustomValidity("Digite um ano com apenas 4 números");
        return false
    }

    inputData.setCustomValidity("");
    return true;

}


async function atualizarAutor() {

    const resposta = await fetch(`http://localhost:8080/autores/${id}`, {
        method: "PUT",
        headers : {"Content-Type": "application/json"},
        body: JSON.stringify({
            nome: nome.value,
            nacionalidade: nacionalidade.value,
            dataNascimento: dataNascimento.value
        })
    })
    
    if(resposta.ok){
        window.location.href = `detalhes.html?id=${id}`;
    }else{
        const dados = await resposta.json();
        const div = document.getElementById("error");
        const p = document.getElementById("error-message");
        console.log(dados.mensagem)
        p.textContent = dados.mensagem;
        div.style.display = "flex"
    }
    
}