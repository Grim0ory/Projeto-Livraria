const params = new URLSearchParams(window.location.search);
const nome = params.get("nome");
const nacionalidade = params.get("nacionalidade");
const tabela = document.getElementsByTagName("table")[0];
tabela.style.display = "none";

async function listarAutores(){
    const resposta = await fetch("http://localhost:8080/autores");
    const autores = await resposta.json();
    const tbody = document.getElementById("tabela-autores");
    tbody.innerHTML = "";
    
    autores.forEach(autor =>{
        const tr = document.createElement("tr");

        const tdNome = document.createElement("td");
        const tdNacionalidade = document.createElement("td");
        const tdDataNascimento = document.createElement("td");
        const detalhes = document.createElement("td");

        const link = document.createElement("a");
       
        tdNome.textContent = autor.nome;
        tdNacionalidade.textContent = autor.nacionalidade;
        tdDataNascimento.textContent = formatarData(autor.dataNascimento);

        link.href = `detalhes.html?id=${autor.id}`;
        link.textContent = "Detalhes";
        link.classList.add("btn-detalhes");
        detalhes.appendChild(link);


        tr.appendChild(tdNome);
        tr.appendChild(tdNacionalidade);
        tr.appendChild(tdDataNascimento);
        tr.appendChild(detalhes);

        tbody.appendChild(tr);

        tabela.style.display = "table";
    });
}

async function pesquisarAutor() {

    const resposta = await fetch(`http://localhost:8080/autores?nome=${nome}&nacionalidade=${nacionalidade}`)
    const autores = await resposta.json();

    const tbody = document.getElementById("tabela-autores");
    tbody.innerHTML = "";

    autores.forEach(autor =>{
        const tr = document.createElement("tr");

        const tdNome = document.createElement("td");
        const tdNacionalidade = document.createElement("td");
        const tdDataNascimento = document.createElement("td");
        const detalhes = document.createElement("td");

        const link = document.createElement("a");

        

        tdNome.textContent = autor.nome;
        tdNacionalidade.textContent = autor.nacionalidade;
        tdDataNascimento.textContent = formatarData(autor.dataNascimento);

        link.href = `detalhes.html?id=${autor.id}`;
        link.textContent = "Detalhes";
        link.classList.add("btn-detalhes");
        detalhes.appendChild(link);

        
        tr.appendChild(tdNome);
        tr.appendChild(tdNacionalidade);
        tr.appendChild(tdDataNascimento);
        tr.appendChild(detalhes);

        tbody.appendChild(tr);

        tabela.style.display = "table";
    });
    
}

function formatarData(dataString){
    const [ano, mes, dia] = dataString.split("-");

    return `${dia}/${mes}/${ano}`;

}

if(!nome && !nacionalidade){
    listarAutores();
}else{
    pesquisarAutor();
}