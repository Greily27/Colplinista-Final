package com.sena.colplinista.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
@Entity
@Table(name = "eventos")
public class Eventos {

	public enum Categoria {
		ACADEMICO, DEPORTIVO, CULTURAL, TALLER, CONFERENCIA, CEREMONIA
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String titulo;

	@Column(length = 1000)
	private String descripcion;

	private String lugar;

	private LocalDate fecha;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Categoria categoria;

	private String categoriaExtra;

	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "evento_fotos", joinColumns = @JoinColumn(name = "evento_id"))
	@Column(name = "foto_url")
	private List<String> fotos = new ArrayList<>();

	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "evento_videos", joinColumns = @JoinColumn(name = "evento_id"))
	@Column(name = "video_url")
	private List<String> videos = new ArrayList<>();

	public Eventos() {
	}

	public Eventos(Long id, String titulo, String descripcion, String lugar, LocalDate fecha, Categoria categoria,
			String categoriaExtra, List<String> fotos, List<String> videos) {
		this.id = id;
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.lugar = lugar;
		this.fecha = fecha;
		this.categoria = categoria;
		this.categoriaExtra = categoriaExtra;
		this.fotos = fotos;
		this.videos = videos;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getLugar() {
		return lugar;
	}

	public void setLugar(String lugar) {
		this.lugar = lugar;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public String getCategoriaExtra() {
		return categoriaExtra;
	}

	public void setCategoriaExtra(String categoriaExtra) {
		this.categoriaExtra = categoriaExtra;
	}

	public List<String> getFotos() {
		return fotos;
	}

	public void setFotos(List<String> fotos) {
		this.fotos = fotos;
	}

	public List<String> getVideos() {
		return videos;
	}

	public void setVideos(List<String> videos) {
		this.videos = videos;
	}

	@Override
	public String toString() {
		return "Eventos{" + "id=" + id + ", titulo='" + titulo + '\'' + ", categoria=" + categoria + ", fotos="
				+ fotos.size() + ", videos=" + videos.size() + '}';
	}
}
