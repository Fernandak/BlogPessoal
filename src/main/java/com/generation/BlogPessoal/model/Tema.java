package com.generation.BlogPessoal.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@Entity
@Table(name="tb_tema")

public class Tema {

		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private long id;

		@NotNull
		@Size (min=4, max=100)
		private String descricao;
		
		
		//quando atualizar vai atualizar todos 
		@OneToMany(mappedBy ="tema", cascade = CascadeType.ALL)
		@JsonIgnoreProperties("tb_tema")
		private List<PostagemModel> postagem;
		

		public long getId() {
			return id;
		}

		public void setId(long id) {
			this.id = id;
		}

		public String getDescricao() {
			return descricao;
		}

		public void setDescricao(String descricao) {
			this.descricao = descricao;
		}

		public List<PostagemModel> getPostagem() {
			return postagem;
		}

		public void setPostagem(List<PostagemModel> postagem) {
			this.postagem = postagem;
		}		
	
}

