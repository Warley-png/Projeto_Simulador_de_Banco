
package com.mycompany.simuladorbanco;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Warley
 */
public class Cliente {
    private String nome;
    private String cpf;
    private int agencia;
    private int senha;
    private double saldo;
    private double limite;
    
    private List<Double>operacoesCredito;
    private List<Double>operacoesDebito;

    public Cliente() {
    }

    

    public Cliente(String nome, String cpf, int agencia, int senha, double saldoInicial, double limite, List<Double> operacoesCredito, List<Double> operacoesDebito) {
        this.nome = nome;
        this.cpf = cpf;
        this.agencia = agencia;
        this.senha = senha;
        this.saldo = saldoInicial;
        this.limite = 000.00;
        this.operacoesCredito = new ArrayList<>();
        this.operacoesDebito = new ArrayList<>();
    }
    
    //validar acesso conta
    public boolean autenticar(int agenciaInformada, int senhaInformada){
        return this.agencia == agenciaInformada && this.senha==senhaInformada;
    }
    public boolean sacar(double valor){
        if(valor<=0){
            System.out.println("Valor de saque inválido.");
            return false;
        }
        if(valor>(this.saldo + this.limite)){
            System.out.println("Saldo e limite insuficientes para está operação!");
            return false;
        }
        this.saldo -= valor;
        this.operacoesDebito.add(valor);
        System.out.println("Saque de R$" + valor +"realizado com sucesso!");
        return true;
    
    }
    public void depositar(double valor){
        if(valor > 0){
            this.saldo += valor;
            this.operacoesCredito.add(valor);
            System.out.println("Depósito R$" + valor + "realizado com sucesso!");
        }else{
            System.out.println("Valor de depósito inválido.");
        }
    }
    
    public void exibirSaldo(){
        System.out.println("\n=== SALDO DE " + this.nome.toUpperCase() + "===");
        System.out.printf("Saldo Atual:    R$%.2f\n" , this.saldo);
        System.out.printf("Limite:         R$%.2f\n " , this.limite);
        System.out.printf("Disponível:     R$%.2f\n " , (this.saldo + this.limite));
        System.out.println("========================");
    }
    public void exibirExtrato(){
        System.out.println("\n=== EXTRATO BANCÁRIO ===");
        System.out.println("--- CRÉDITOS ---");
        if(operacoesCredito.isEmpty()){
            System.out.println("Nenhum Depósito Realizado.");
        }else{
            for(double valor : operacoesCredito){
                System.out.println("(+) Depósito: R$ " +  valor);
            }
        }
        System.out.println("\n--- DÉBITOS ---");
        if(operacoesDebito.isEmpty()){
            System.out.println("Nenhum saque realizado.");
        }else{
            for(double valor : operacoesDebito){
                System.out.println("(-) Saque:    R$" + valor);
            }
        }
        System.out.println("-------------------------------------------");
        exibirSaldo();
    }
    public String getNome(){
        return nome;
    }
    
    
    
}
