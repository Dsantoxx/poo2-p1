package org.model;

    public class Cinema {
        private String nome;

        public Cinema() {}
        public Cinema(String nome) {
            this.nome = nome;
        }

        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }
    }
