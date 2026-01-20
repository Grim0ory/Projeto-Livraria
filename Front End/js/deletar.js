const deletar = document.getElementById("delete");
const params = new URLSearchParams(window.location.search);
const idAction = params.get("id");


deletar.addEventListener("click", () => deletarAutor());

async function deletarAutor() {
    
    try{
        const resposta = await fetch(`http://localhost:8080/autores/${idAction}`,{
        method: "DELETE"
        });

        if(resposta.ok){
            window.location.href = "listar.html";
        }else{
            const dados = await resposta.json();
            const div = document.getElementById("error");
            const p = document.getElementById("error-message");
            console.log(dados.mensagem)
            p.textContent = dados.mensagem;
            div.style.display = "flex"
        }

    }catch(e){
        window.location.href = `detalhes.html?id=${id}`;
    }


}