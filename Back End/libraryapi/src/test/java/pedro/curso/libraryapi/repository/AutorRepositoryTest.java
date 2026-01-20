package pedro.curso.libraryapi.repository;

import net.bytebuddy.asm.Advice;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import pedro.curso.libraryapi.model.Autor;
import pedro.curso.libraryapi.model.GeneroLivro;
import pedro.curso.libraryapi.model.Livro;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@SpringBootTest
public class AutorRepositoryTest {

    @Autowired
    AutorRepository repository;

    @Autowired
    LivroRepository livroRepository;

    @Test
    public void salvarTest(){
        Autor autor = new Autor();
        autor.setNome("Mateus");
        autor.setNacionalidade("Brasileira");
        autor.setDataNascimento(LocalDate.of(1990,3,10));

        var autorSalvo = repository.save(autor);
        System.out.println("Autor Salvo" + autorSalvo);
    }

    @Test
    public void atualizarTest(){
        var id = UUID.fromString("d02bbe3d-b2a5-4a96-acbe-2103374cb951");
        Optional<Autor> possivelAutor = repository.findById(id);

        if(possivelAutor.isPresent()) {

            Autor autorEncontrado = possivelAutor.get();
            System.out.println("Dados do Autor:");
            System.out.println(possivelAutor.get());

            autorEncontrado.setDataNascimento(LocalDate.of(1995,1,25));

            repository.save(autorEncontrado);
        }
    }

    @Test
    public void listarTodos(){
        List<Autor> lista = repository.findAll();
        lista.forEach(System.out::println);
    }

    @Test
    public void countTest(){
        System.out.println("Contagem de autores: " + repository.count());
    }

    @Test
    public void deletePorIdTest(){
        var id = UUID.fromString("ba837ccc-ebb6-4eb4-9c97-5c9c367073b1");
        repository.deleteById(id);

    }

    @Test
    public void deleteTest(){
        var id = UUID.fromString("1801166a-b372-473f-af6b-6c6a8440cfca");
        var maria = repository.findById(id).get();
        repository.delete(maria);

    }

    @Test
    void salvarAutorComLivrosTest(){
        Autor autor = new Autor();
        autor.setNome("Peter");
        autor.setNacionalidade("Americano");
        autor.setDataNascimento(LocalDate.of(1980,9,21));

        Livro livro =  new Livro();
        livro.setIsbn("20847-84874");
        livro.setPreco(BigDecimal.valueOf(204));
        livro.setGenero(GeneroLivro.MISTERIO);
        livro.setTitulo("O roubo da casa assombrada");
        livro.setDataPublicacao(LocalDate.of(1999, 2, 11));
        livro.setAutor(autor);

        Livro livro2 =  new Livro();
        livro2.setIsbn("30817-84874");
        livro2.setPreco(BigDecimal.valueOf(650));
        livro2.setGenero(GeneroLivro.MISTERIO);
        livro2.setTitulo("O roubo da casa assombrada");
        livro2.setDataPublicacao(LocalDate.of(2000, 2, 11));
        livro2.setAutor(autor);

        autor.setLivros(new ArrayList<>());
        autor.getLivros().add(livro);
        autor.getLivros().add(livro2);

        repository.save(autor);

        //livroRepository.saveAll(autor.getLivros());
    }

    @Test
    void listarLivrosAutor(){
        var id = UUID.fromString("48777c55-c17d-4deb-97c5-c98d787f0ab9");
        var autor = repository.findById(id).get();
        //buscar os livros do autor

        List<Livro> LivrosLista = livroRepository.findByAutor(autor);
        autor.setLivros(LivrosLista);


        autor.getLivros().forEach(System.out::println);
    }
}
