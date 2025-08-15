
package test.com.empresa.gestaoferias;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.empresa.gestaoferias.exception.ApplicationException;
import com.empresa.gestaoferias.model.Funcionario;
import com.empresa.gestaoferias.repository.FuncionarioRepository;

public class FuncionarioTest {
    
    Funcionario funcionarioOK = new Funcionario("maria");
    Funcionario funcionarioNOK = new Funcionario("123456");

    @Test
    public void nomeValidoNaoLancaExcecao(){
        assertDoesNotThrow(() -> FuncionarioRepository.addFuncionario(funcionarioOK));
    }

    @Test
    public void nomeInvalidoLancaExcecao(){
        Exception e = assertThrows(ApplicationException.class, () -> FuncionarioRepository.addFuncionario(funcionarioNOK));
        assertEquals("ERRO: Nome do Funcionário não pode conter números: "+funcionarioNOK.getNome(), e.getMessage());
    }
}
