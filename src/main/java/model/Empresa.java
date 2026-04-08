package model;

import javax.swing.JOptionPane;

public class Empresa {
    private String nome;
    private String endereço;
    private String cidade;
    private String estado;
    private String cep;
    private String telefone;
    
    public Empresa(){
   
            this("", "", "", "", "", "");

    
    
}

    public Empresa (String nome, String endereço, String cidade, String estado, String cep, String telefone) {
        this.nome = nome;
        this.endereço = endereço;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereço() {
        return endereço;
    }

    public void setEndereço(String endereço) {
        this.endereço = endereço;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
public void leitura() {
    
    setNome (JOptionPane.showInputDialog("Digite o Nome: "));
    setEndereço(JOptionPane.showInputDialog("Digite o Endereço: "));
    setCidade (JOptionPane.showInputDialog("Digite a Cidade: "));
    setEstado (JOptionPane.showInputDialog("Digite o Estado: "));
    setCep (JOptionPane.showInputDialog("Digite o Cep: "));
    setTelefone (JOptionPane.showInputDialog("Digite o Telefone: "));
}
    public void imprimir() { 
        System.out.print ("Nome: " + getNome());
        System.out.print ("Endereço: " + getEndereço());
        System.out.print ("Cidade: " + getCidade());
        System.out.print ("Estado: " + getEstado());
        System.out.print ("Cep: " + getCep());
        System.out.print ("Telefone: " + getTelefone());
    }
}