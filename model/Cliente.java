package model;
public class Cliente extends Pessoa{
    private String cpf;
    
    public Cliente() {
    }

    public Cliente(String nome, String telefone, String cpf) {
        super(nome, telefone);
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        if(cpf.length() != 11){
            System.out.println("CPF inválido!");
        }else{
            this.cpf = cpf;
        }
    }
}