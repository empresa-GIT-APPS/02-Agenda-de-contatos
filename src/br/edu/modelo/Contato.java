package br.edu.modelo;

public class Contato {
	private int id;
	private String nome;
    private String celular;
    private String email;
	private String categoria;
	private boolean favorito;
	private String endereco;
	private String observacoes;

    public Contato() {
		this.categoria = "Geral";
	}

    public Contato(String nome, String celular, String email) {
		this.nome = nome;
		this.celular = celular;
		this.email = email;
		this.categoria = "Geral";
	}

    public Contato(int id, String nome, String celular, String email) {
        this.id = id;
        this.nome = nome;
        this.celular = celular;
        this.email = email;
		this.categoria = "Geral";
    }

	public Contato(String nome, String celular, String email, String categoria,
			boolean favorito, String endereco, String observacoes) {
		this(0, nome, celular, email, categoria, favorito, endereco, observacoes);
	}

	public Contato(int id, String nome, String celular, String email, String categoria,
			boolean favorito, String endereco, String observacoes) {
		this.id = id;
		this.nome = nome;
		this.celular = celular;
		this.email = email;
		this.categoria = categoria == null || categoria.isBlank() ? "Geral" : categoria;
		this.favorito = favorito;
		this.endereco = endereco;
		this.observacoes = observacoes;
	}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCelular() {
		return celular;
	}

	public void setCelular(String celular) {
		this.celular = celular;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCategoria() { return categoria; }
	public void setCategoria(String categoria) {
		this.categoria = categoria == null || categoria.isBlank() ? "Geral" : categoria;
	}
	public boolean isFavorito() { return favorito; }
	public boolean getFavorito() { return favorito; }
	public void setFavorito(boolean favorito) { this.favorito = favorito; }
	public String getEndereco() { return endereco; }
	public void setEndereco(String endereco) { this.endereco = endereco; }
	public String getObservacoes() { return observacoes; }
	public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
	@Override
	public String toString() {
		return "ID: " + id + "\nNome: " + nome + "\nCelular: " + celular
				+ "\nEmail: " + email + "\nCategoria: " + categoria
				+ "\nFavorito: " + (favorito ? "Sim" : "Não")
				+ "\nEndereço: " + endereco + "\nObservações: " + observacoes;
	}
}
