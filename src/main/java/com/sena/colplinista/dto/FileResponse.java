package com.sena.colplinista.dto;

import java.time.LocalDateTime;

public class FileResponse {
	private String id;
	private String name;
	private String url;
	private String downloadUrl;
	private long size;
	private String mimeType;
	private LocalDateTime uploadDate;

	// Constructores
	public FileResponse() {
	}

	public FileResponse(String id, String name, String url, String downloadUrl, long size, String mimeType,
			LocalDateTime uploadDate) {
		this.id = id;
		this.name = name;
		this.url = url;
		this.downloadUrl = downloadUrl;
		this.size = size;
		this.mimeType = mimeType;
		this.uploadDate = uploadDate;
	}

	// Getters y Setters
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getDownloadUrl() {
		return downloadUrl;
	}

	public void setDownloadUrl(String downloadUrl) {
		this.downloadUrl = downloadUrl;
	}

	public long getSize() {
		return size;
	}

	public void setSize(long size) {
		this.size = size;
	}

	public String getMimeType() {
		return mimeType;
	}

	public void setMimeType(String mimeType) {
		this.mimeType = mimeType;
	}

	public LocalDateTime getUploadDate() {
		return uploadDate;
	}

	public void setUploadDate(LocalDateTime uploadDate) {
		this.uploadDate = uploadDate;
	}
}