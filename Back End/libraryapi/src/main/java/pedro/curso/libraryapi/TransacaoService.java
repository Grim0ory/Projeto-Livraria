package pedro.curso.libraryapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pedro.curso.libraryapi.model.Autor;
import pedro.curso.libraryapi.model.GeneroLivro;
import pedro.curso.libraryapi.model.Livro;
import pedro.curso.libraryapi.repository.AutorRepository;
import pedro.curso.libraryapi.repository.LivroRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
public class TransacaoService {
    @Autowired
    private AutorRepository autorRepository;

    @Autowired
    private LivroRepository livroRepository;


    @Transactional
    public void salvarLivroComFoto(){
        // salva o livro
        //repository.save(livro)

        // pega o id do livro = livro.getId();
        //var id = livro.getId();

        // salva foto do livro -> bucket na nuvem
        //bucketServe.salvar(livro.getFoto(), id + ".png");

        // atualizar o nome do arquivo que foi salvo
        // livro.setNomeArquivoFoto(id + ".png")
    }

    @Transactional
    public void atualizacaoSemAtualizar(){
        var livro = livroRepository
                .findById(UUID.fromString("dfd982d7-1856-493f-8341-68b83adf9faa"))
                .orElse(null);

        livro.setDataPublicacao(LocalDate.of(2024, 6, 1));

    }



    @Transactional
    public void executar(){
        // salva o autor
        Autor autor = new Autor();
        autor.setNome("Teste José");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1992,7,23));

        autorRepository.save(autor);


        // salvar o livro
        Livro livro =  new Livro();
        livro.setIsbn("91887-84574");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setTitulo("Teste Livro da Francisca");
        livro.setDataPublicacao(LocalDate.of(1980, 1, 2));

        livro.setAutor(autor);

        livroRepository.save(livro);

        if(autor.getNome().equals("Teste José")){
            throw new RuntimeException("Rollback!");
        }
    }
}
