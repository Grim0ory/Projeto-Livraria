package pedro.curso.libraryapi.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import pedro.curso.libraryapi.TransacaoService;

@SpringBootTest
public class TransacoesTest {

    @Autowired
    TransacaoService transacaoService;


    //@Test
    /*void transacoesSimples(){
        transacaoService.executar();
    }*/

    @Test
    void transacoesEstadoManaged(){
        transacaoService.atualizacaoSemAtualizar();
    }
}
