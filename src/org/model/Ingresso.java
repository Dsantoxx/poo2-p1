package org.model;

    public class Ingresso {
        private String tipo; // "inteira" ou "meia"
        private Cliente cliente;
        private Funcionario funcionario;
        private Sessao sessao;

        public Ingresso() {}
        public Ingresso(String tipo, Cliente cliente, Funcionario funcionario, Sessao sessao) {
            this.tipo = tipo;
            this.cliente = cliente;
            this.funcionario = funcionario;
            this.sessao = sessao;
        }

        public String getTipo() { return tipo; }
        public void setTipo(String tipo) { this.tipo = tipo; }
        public Cliente getCliente() { return cliente; }
        public void setCliente(Cliente cliente) { this.cliente = cliente; }
        public Funcionario getFuncionario() { return funcionario; }
        public void setFuncionario(Funcionario funcionario) { this.funcionario = funcionario; }
        public Sessao getSessao() { return sessao; }
        public void setSessao(Sessao sessao) { this.sessao = sessao; }
    }