package pedro.curso.libraryapi.repository;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import pedro.curso.libraryapi.model.Autor;
import pedro.curso.libraryapi.model.GeneroLivro;
import pedro.curso.libraryapi.model.Livro;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@SpringBootTest
class LivroRepositoryTest {

    @Autowired
    LivroRepository repository;

    @Autowired
    AutorRepository autorRepository;

    @Test
    void salvarTest(){
        Livro livro =  new Livro();
        livro.setIsbn("90385-64874");
        livro.setPreco(BigDecimal.valueOf(350));
        livro.setGenero(GeneroLivro.CIENCIA);
        livro.setTitulo("Mundo invertido");
        livro.setDataPublicacao(LocalDate.of(1995, 3, 26));

        Autor autor = autorRepository.findById(UUID.fromString("0ef92268-a041-45a0-bbdc-c9b5c5f39aa3")).orElse(null);
        livro.setAutor(autor);

        repository.save(livro);

    }

    @Test
    void salvarAutorELivroTest(){
        Livro livro =  new Livro();
        livro.setIsbn("90887-84874");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setTitulo("terceiro livro");
        livro.setDataPublicacao(LocalDate.of(1980, 1, 2));

        Autor autor = new Autor();
        autor.setNome("Giovanna");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1998,7,23));

        autorRepository.save(autor);

        livro.setAutor(autor);

        repository.save(livro);

    }

    @Test
    void salvarCascadeTest(){
        Livro livro =  new Livro();
        livro.setIsbn("90887-84874");
        livro.setPreco(BigDecimal.valueOf(100));
        livro.setGenero(GeneroLivro.FICCAO);
        livro.setTitulo("outro livro");
        livro.setDataPublicacao(LocalDate.of(1980, 1, 2));

        Autor autor = new Autor();
        autor.setNome("Maria");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1995,3,8));

        livro.setAutor(autor);

        repository.save(livro);

    }

    @Test
    void atualizarAutorDoLivro(){
        UUID id = UUID.fromString("5f1cc745-e013-43a7-a1ad-81b7ccdd31ac");
        var livroParaAtualizar = repository.findById(id).orElse(null);

        UUID idAutor = UUID.fromString("62687899-98a1-4e04-b682-e784e6ed58a2");
        Autor maria = autorRepository.findById(idAutor).orElse(null);

        livroParaAtualizar.setAutor(maria);

        repository.save(livroParaAtualizar);
    }

    @Test
    void deletar(){
        UUID id = UUID.fromString("459fde3e-0803-4629-abb0-e758ad61aa9d");
        repository.deleteById(id);
    }

    @Test
    void deletarCascade(){
        UUID id = UUID.fromString("5f1cc745-e013-43a7-a1ad-81b7ccdd31ac");
        repository.deleteById(id);
    }


    @Test
    @Transactional
    void buscarlivroTest(){
        UUID id = UUID.fromString("dfd982d7-1856-493f-8341-68b83adf9faa");
        Livro livro = repository.findById(id).orElse(null);
        System.out.println("Livro: ");
        System.out.println(livro.getTitulo());

        System.out.println("Autor: ");
        System.out.println(livro.getAutor().getNome());
    }

    @Test
    void pesquisarPorTitulo(){
        List<Livro> lista = repository.findByTitulo("O roubo da casa assombrada");
        lista.forEach(System.out::println);
    }

    @Test
    void pesquisarPorIsbn(){
        List<Livro> lista = repository.findByIsbn("90887-84874");
        lista.forEach(System.out::println);
    }

    @Test
    void pesquisarPorTituloEPreco(){
        //var preco = new BigDecimal(204.00);
        var preco = BigDecimal.valueOf(204.00);
        String tituloPesquisa = "O roubo da casa assombrada";


        List<Livro> lista = repository.findByTituloAndPreco(tituloPesquisa, preco);
        lista.forEach(System.out::println);
    }

    @Test
    void listarLivrosComQueryJPQL(){
        var resultado = repository.listarTodosOrdenadoPorTituloAndPreco();

        resultado.forEach(System.out::println);
    }

    @Test
    void listarAutoresDosLivros(){
        var resultado = repository.listarAutoresDosLivros();

        resultado.forEach(System.out::println);
    }

    @Test
    void listarTitulosNaoRepetidosDosLivros(){
        var resultado = repository.listarNomesDiferentesLivros();

        resultado.forEach(System.out::println);
    }

    @Test
    void listarGenerosDeLivrosAutoresBrasileiros(){
        var resultado = repository.listarGenerosAutoresBrasileiros();

        resultado.forEach(System.out::println);
    }

    @Test
    void listarPorGeneroQueryParam(){
        var resultado = repository.findByGenero(GeneroLivro.MISTERIO, "preco");

        resultado.forEach(System.out::println);
    }

    @Test
    void listarPorGeneroPositionalParamTest(){
        var resultado = repository.findByGeneroPositionalParameters(GeneroLivro.MISTERIO, "preco");

        resultado.forEach(System.out::println);
    }

    @Test
    void deletePorGenero(){
        repository.deleteByGenero(GeneroLivro.CIENCIA);
    }

    @Test
    void updateDataPublicacaoTest(){
        repository.updateDataPublicaco(LocalDate.of(2000,1,1));
    }
}