package com.empresa.gestaoferias.repository;

import java.util.ArrayList;
import java.util.List;

import com.empresa.gestaoferias.exception.ApplicationException;
import com.empresa.gestaoferias.model.Funcionario;

public class FuncionarioRepository {

    private static List<Funcionario> funcionarios;

    static {
        funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("margarida"));
        funcionarios.add(new Funcionario("leopoldo"));
        funcionarios.add(new Funcionario("genoveva"));
        funcionarios.add(new Funcionario("genésio"));
        funcionarios.add(new Funcionario("lopesina"));
        funcionarios.add(new Funcionario("barusco"));
        funcionarios.add(new Funcionario("amelie"));
        funcionarios.add(new Funcionario("baby sauro"));
        funcionarios.add(new Funcionario("ofélia"));
        funcionarios.add(new Funcionario("afonso"));
    }

    public static List<Funcionario> listarFuncionarios(){
        return funcionarios;
    }

    public static void addFuncionario(Funcionario funcionario){
        if(!funcionario.getNome().isBlank() && funcionario.getNome().chars().anyMatch(Character::isDigit)){
            throw new ApplicationException("ERRO: Nome do Funcionário não pode conter números: "+funcionario.getNome());
        }
        funcionarios.add(funcionario);
    }

}
