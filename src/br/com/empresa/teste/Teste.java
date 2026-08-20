package br.com.empresa.teste;

import br.com.empresa.beans.Funcionario;

import java.util.Scanner;

public class Teste {

    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario();

        funcionario.setNome("Pedro");
        funcionario.setSexo("Masculino");
        funcionario.setIdade(18);
        funcionario.setCargo("Estudante");

        System.out.println("Nome: " + funcionario.getNome());
        System.out.println("Sexo: " + funcionario.getSexo());
        System.out.println("Idade: " + funcionario.getIdade());
        System.out.println("Cargo: " + funcionario.getCargo());
    }

}
