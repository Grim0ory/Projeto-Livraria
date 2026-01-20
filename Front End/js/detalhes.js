const url = new URLSearchParams(window.location.search);
const id = url.get("id");
const atualizar = document.getElementById("update");

atualizar.addEventListener("click", ()=>{
    window.location.href = `atualizar.html?id=${id}`;
})


async function carregarAutor() {
    try{
        const resposta = await fetch (`http://localhost:8080/autores/${id}`);
        const autor = await resposta.json();

        const nome = document.getElementById("name-author");
        const nacionalidade = document.getElementById("nationality-author");
        const data = document.getElementById("date-birth");

        console.log(autor.nome);

        nome.innerHTML = "";
        nacionalidade.innerHTML = "";
        data.innerHTML = "";


        nome.textContent = autor.nome;
        nacionalidade.textContent = autor.nacionalidade;
        data.textContent = formatarData(autor.dataNascimento);

    }catch(e){
        window.location.href  = "listar.html";
    }
    
}

function formatarData(dataString){
    const [ano, mes, dia] = dataString.split("-");

    return `${dia}/${mes}/${ano}`;

}

carregarAutor();
console.log(id);