package br.com.clinica.model.entities;

import java.util.ArrayList;
import java.util.List;

public class Receituario {
	private int codigo;
	private String observacao;
	private Prontuario prontuario;
	private List<ItemReceituario> itens = new ArrayList<>();

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public Prontuario getProntuario() {
		return prontuario;
	}

	public void setProntuario(Prontuario prontuario) {
		this.prontuario = prontuario;
	}

	public List<ItemReceituario> getItens() {
		return itens;
	}

	public void setItens(List<ItemReceituario> itens) {
		this.itens = itens;
	}
}