package com.empresa.gestaoferias.app;

import com.empresa.gestaoferias.model.Funcionario;
import com.empresa.gestaoferias.repository.FuncionarioRepository;

public class App {
    public static void main(String[] args) throws Exception {
        new App().inicia();
    }
        
    private void inicia() {
        var listarFuncionarios = FuncionarioRepository.listarFuncionarios();
        FuncionarioRepository.addFuncionario(new Funcionario("natanaely fátima"));
        FuncionarioRepository.addFuncionario(new Funcionario("123456"));

        listarFuncionarios.stream()
            .forEach(f -> System.out.println(f));
    }
}
