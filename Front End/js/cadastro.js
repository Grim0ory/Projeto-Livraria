const form = document.getElementById("formAutor");
const inputData = document.getElementById("dataNascimento");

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
    cadastrarAutor();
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


async function cadastrarAutor(){
    const nome = document.getElementById("nome").value;
    const nacionalidade = document.getElementById("nacionalidade").value;
    const dataNascimento = document.getElementById("dataNascimento").value;
    try{
        const resposta = await fetch("http://localhost:8080/autores", {
            method: "POST",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify({
                nome: nome,
                nacionalidade: nacionalidade,
                dataNascimento: dataNascimento
            })
            
        })

        console.log("Status HTTP: " + resposta.status);

        if(resposta.ok){
            const location = resposta.headers.get("Location");
            console.log("Local: " + location);
            window.location.href = "listar.html"
            
        }else{
            const dados = await resposta.json();
            console.log("Resposta do servidor: ", JSON.stringify(dados, null, 2));
            
            const div = document.getElementById("error");
            const p = document.getElementById("error-message");
            console.log(dados.mensagem)
            p.textContent = dados.mensagem;
            div.style.display = "flex"
        }

    }catch(erro){
        console.log("Erro de servidor: " + erro);
    }

}