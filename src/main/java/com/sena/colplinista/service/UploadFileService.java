package com.sena.colplinista.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class UploadFileService {

	private final Logger log = LoggerFactory.getLogger(UploadFileService.class);

	// Carpeta base
	private final String BASE_FOLDER = "uploads/matriculas/";

	/**
	 * 📌 Guarda un archivo PDF dentro de una carpeta por matrícula.
	 *
	 * @param archivo     MultipartFile subido desde el formulario
	 * @param idMatricula ID de la matrícula
	 * @return Ruta del archivo guardado
	 */
	public String subirArchivo(MultipartFile archivo, Integer idMatricula) throws IOException {

		if (archivo == null || archivo.isEmpty()) {
			throw new IOException("Archivo vacío o nulo.");
		}

		// Validar PDF
		if (!archivo.getOriginalFilename().toLowerCase().endsWith(".pdf")) {
			throw new IOException("Solo se permiten archivos PDF.");
		}

		// Crear carpeta por matrícula
		String folderRuta = BASE_FOLDER + idMatricula + "/";
		File folder = new File(folderRuta);

		if (!folder.exists()) {
			folder.mkdirs();
		}

		// Nombre único
		String fileName = System.currentTimeMillis() + "_" + archivo.getOriginalFilename();

		Path rutaArchivo = Paths.get(folderRuta + fileName);

		try {
			Files.write(rutaArchivo, archivo.getBytes());
			log.info("Archivo guardado en: {}", rutaArchivo.toString());
			return rutaArchivo.toString();

		} catch (IOException e) {
			throw new IOException("Error al guardar archivo: " + e.getMessage(), e);
		}
	}
}
