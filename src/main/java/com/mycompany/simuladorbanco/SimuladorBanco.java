/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.simuladorbanco;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Warley
 */
public class SimuladorBanco {
    
    private static Scanner sc = new Scanner(System.in).useLocale(java.util.Locale.US);
    private static Cliente clienteCadastrado;

    public static void main(String[] args) {
        
        cadastrarCliente();
       
    }
    private static void cadastrarCliente(){
        System.out.println("=== SISTEMA DE CADASTRO ===");
        System.out.println("Digite o nome do cliente:");
        String nome = sc.nextLine();
        
        System.out.println("Digite CPF do cliente:");
        String cpf = sc.nextLine();
        
        
        System.out.println("Defina o número da agência:");
        
        int agencia = sc.nextInt();
        
        System.out.println("Defina senha de acesso:");
        int senha =  sc.nextInt();
        
        System.out.println("Informe o saldo de abertura de conta: R$ ");
        double saldoInicial = sc.nextDouble();
        sc.nextLine(); // limpa buffer do teclado.
        
        clienteCadastrado =  new Cliente(nome, cpf, agencia, senha, saldoInicial, 500.00, new ArrayList<>(), new ArrayList<>());
        System.out.println("\nCadastro realizado com sucesso!\n" + nome);
        limparTela();
        login();
    }
    private static void login(){
        System.out.println("=== TELA DE ACESSO ===");
        boolean autenticado = false;
        
        while(!autenticado){
            System.out.println("Informe a Agência: ");
            int agenciaInput = sc.nextInt();
            System.out.println("Informe a Senha: ");
            int senhaInput = sc.nextInt();
            
            autenticado = clienteCadastrado.autenticar(agenciaInput, senhaInput);
            if(!autenticado){
                System.out.println("\n⚠️ Agência ou senha inválidas! Tente novamente.\n");
            }
        }
        System.out.println("\nAcesso concedido! Bem-Vindo(a), " + clienteCadastrado.getNome());
        limparTela();
        menu();
    }
    private static void menu(){
        int opcao = 0;
        do{
            System.out.println("\n=== MENU PRINCIPAL");
            System.out.println("1 - Consultar Saldo");
            System.out.println("2 - Consultar Extrato");
            System.out.println("3 - Realizar Saque");
            System.out.println("4 - Realizar Depósito");
            System.out.println("5 - Sair do Sistema");
            System.out.println("Escolha uma Opção: ");
            opcao = sc.nextInt();
            limparTela();
       
        switch(opcao){
            case 1:
                clienteCadastrado.exibirSaldo();
                retorno();
                break;
            case 2:
                clienteCadastrado.exibirExtrato();
                retorno();
                break;
            case 3:
                System.out.println("Informe o valor que deseja sacar : R$");
                double valorSaque = sc.nextDouble();
                clienteCadastrado.sacar(valorSaque);
                retorno();
                break;
            case 4:
                System.out.println("Informe o valor a ser depositado: R$ ");
                double valorDeposito = sc.nextDouble();
                clienteCadastrado.depositar(valorDeposito);
                retorno();
                break;
            case 5:
                System.out.println("Sessão encerada com segurança.Volte sempre!");
                break;
            default:
                System.out.println("Opção Inválida! Selecione opção válida de 1 a 5.");
            
        }
       }while(opcao !=5);
    }
    private static void retorno(){
        char voltar;
        do{
            System.out.println("\nDigite 'S' para voltar ao menu principal: ");
            voltar =  sc.next().toUpperCase().charAt(0);
        }while(voltar != 'S');
        limparTela();
        
    }
    private static void limparTela(){
        for(int i=0; i<20;i++){
            System.out.println();
        }
    }
}
