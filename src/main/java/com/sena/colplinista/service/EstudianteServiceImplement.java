package com.sena.colplinista.service;

import com.sena.colplinista.model.Curso;
import com.sena.colplinista.model.Estudiante;
import com.sena.colplinista.model.Rol;
import com.sena.colplinista.model.Usuario;
import com.sena.colplinista.repository.ICursoRepository;
import com.sena.colplinista.repository.IEstudianteRepository;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EstudianteServiceImplement implements IEstudianteService {

	@Autowired
	private IEstudianteRepository estudianteRepository;

	@Autowired
	private IRolService rolService;

	@Autowired
	private IUsuarioService usuarioService;

	@Autowired
	private ICursoService cursoService;

	@Autowired
	private ICursoRepository cursoRepository;

	// ==================== MÉTODOS BASE ====================

	@Override
	public List<Estudiante> findAll() {
		return estudianteRepository.findAll();
	}

	@Override
	public Optional<Estudiante> findById(Integer id) {
		return estudianteRepository.findById(id);
	}

	@Override
	public Estudiante save(Estudiante estudiante) {
		return estudianteRepository.save(estudiante);
	}

	@Override
	public boolean existsByDocumento(String documento) {
		return estudianteRepository.existsByDocumento(documento);
	}

	@Override
	public List<Estudiante> buscarPorNombreODocumento(String filtro) {
		return estudianteRepository.findByNombresContainingIgnoreCaseOrDocumentoContainingIgnoreCase(filtro, filtro);
	}

	@Override
	public List<Estudiante> findByCursoIdCurso(Integer idCurso) {
		return estudianteRepository.findByCursoIdCurso(idCurso);
	}

	@Override
	public List<Estudiante> findEstudiantesActivosPorCurso(Integer idCurso) {
		return estudianteRepository.findEstudiantesActivosPorCurso(idCurso);
	}

	@Override
	public Long countByCursoIdCurso(Integer idCurso) {
		return estudianteRepository.countByCursoIdCurso(idCurso);
	}

	@Override
	public Double findPromedioGeneralActivos() {
		return estudianteRepository.findPromedioGeneralActivos();
	}

	@Override
	public List<Estudiante> findEstudiantesConMejorPromedio() {
		return estudianteRepository.findEstudiantesConMejorPromedio();
	}

	@Override
	public Estudiante buscarPorId(Integer idEstudiante) {
		return estudianteRepository.findById(idEstudiante).orElse(null);
	}

	@Override
	public Optional<Estudiante> findByUsuarioIdUsuario(Integer idUsuario) {
		return estudianteRepository.findByUsuarioIdUsuario(idUsuario);
	}

	@Override
	public Estudiante findByUsuarioId(Integer idUsuario) {
		return estudianteRepository.findByUsuarioIdUsuario(idUsuario).orElse(null);
	}

	// ==================== GUARDAR FOTO ====================

	@Override
	public void guardarFoto(Estudiante estudiante, MultipartFile file) {
		try {
			Path imageDir = Path.of("images");
			if (!Files.exists(imageDir)) {
				Files.createDirectories(imageDir);
			}

			if (file == null || file.isEmpty()) {
				if (estudiante.getFoto() == null || estudiante.getFoto().isEmpty()) {
					estudiante.setFoto("default.jpg");
				}
				return;
			}

			String nombreArchivo = System.currentTimeMillis() + "_" + file.getOriginalFilename();
			Path rutaArchivo = imageDir.resolve(nombreArchivo);

			if (estudiante.getFoto() != null && !estudiante.getFoto().equals("default.jpg")) {
				Files.deleteIfExists(imageDir.resolve(estudiante.getFoto()));
			}

			Files.copy(file.getInputStream(), rutaArchivo, StandardCopyOption.REPLACE_EXISTING);
			estudiante.setFoto(nombreArchivo);

		} catch (IOException e) {
			throw new RuntimeException("Error al guardar la imagen: " + e.getMessage());
		}
	}

	// ==================== ACTUALIZAR ESTUDIANTE ====================

	@Override
	@Transactional
	public void actualizarConUsuario(Integer id, Estudiante estudianteForm, MultipartFile file, IRolService rolSrv,
			IUsuarioService usuSrv, ICursoService cursoSrv) {

		// usar los servicios inyectados si vienen null
		rolSrv = (rolSrv == null ? this.rolService : rolSrv);
		usuSrv = (usuSrv == null ? this.usuarioService : usuSrv);
		cursoSrv = (cursoSrv == null ? this.cursoService : cursoSrv);

		Estudiante estudiante = estudianteRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

		/*
		 * =========================================== 1. ACTUALIZAR CAMPOS BÁSICOS SOLO
		 * SI NO SON NULL ===========================================
		 */
		if (esValido(estudianteForm.getNombres()))
			estudiante.setNombres(estudianteForm.getNombres());

		if (esValido(estudianteForm.getApellidos()))
			estudiante.setApellidos(estudianteForm.getApellidos());

		if (esValido(estudianteForm.getDocumento()))
			estudiante.setDocumento(estudianteForm.getDocumento());

		if (esValido(estudianteForm.getEmail()))
			estudiante.setEmail(estudianteForm.getEmail());

		if (esValido(estudianteForm.getCelular()))
			estudiante.setCelular(estudianteForm.getCelular());

		if (esValido(estudianteForm.getDireccion()))
			estudiante.setDireccion(estudianteForm.getDireccion());

		/*
		 * =========================================== 2. ACTUALIZAR CURSO SOLO SI
		 * REALMENTE CAMBIÓ ===========================================
		 */
		if (estudianteForm.getCurso() != null && estudianteForm.getCurso().getIdCurso() != null) {

			Curso curso = cursoSrv.findById(estudianteForm.getCurso().getIdCurso()).orElse(null);

			estudiante.setCurso(curso);
		}

		/*
		 * =========================================== 3. FOTO — solo si envía una nueva
		 * ===========================================
		 */
		if (file != null && !file.isEmpty()) {
			guardarFoto(estudiante, file);
		}

		/*
		 * =========================================== 4. USUARIO ASOCIADO
		 * ===========================================
		 */
		Usuario usuario = estudiante.getUsuario();

		if (usuario == null) {
			usuario = new Usuario();
			usuario.setPassword(estudianteForm.getDocumento()); // password inicial
		}

		// actualizar usuario SIN borrar datos
		if (esValido(estudianteForm.getNombres()))
			usuario.setNombres(estudianteForm.getNombres());

		if (esValido(estudianteForm.getApellidos()))
			usuario.setApellidos(estudianteForm.getApellidos());

		if (esValido(estudianteForm.getDocumento()))
			usuario.setDocumento(estudianteForm.getDocumento());

		if (esValido(estudianteForm.getEmail()))
			usuario.setEmail(estudianteForm.getEmail());

		// Rol fijo
		Rol rolEst = rolSrv.findByTipoRol("ESTUDIANTE");
		usuario.setRol(rolEst);

		usuario = usuSrv.save(usuario);
		estudiante.setUsuario(usuario);

		/*
		 * =========================================== 5. GUARDAR ESTUDIANTE
		 * ===========================================
		 */
		estudianteRepository.save(estudiante);
	}

	/*
	 * =========================================== MÉTODO REUTILIZABLE PARA VALIDAR
	 * STRINGS ===========================================
	 */
	private boolean esValido(String valor) {
		return valor != null && !valor.trim().isEmpty();
	}

	// ==================== GUARDAR OBSERVACIÓN ====================
	@Override
	public void guardar(Estudiante est) {
		estudianteRepository.save(est);
	}

	@Override
	public void actualizarEstudiante(Integer id, Estudiante estudiante, MultipartFile file) {
		actualizarConUsuario(id, estudiante, file, rolService, usuarioService, cursoService);
	}

	@Override
	@Transactional
	public List<Estudiante> importarDesdeExcel(MultipartFile file) {

		List<Estudiante> listaGuardar = new ArrayList<>();
		List<String> errores = new ArrayList<>();
		List<String> cursosInexistentes = new ArrayList<>();

		try (XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream())) {

			Sheet sheet = workbook.getSheetAt(0);

			for (int i = 1; i <= sheet.getLastRowNum(); i++) {

				Row row = sheet.getRow(i);
				if (row == null)
					continue;

				String nombres = getCellValue(row.getCell(0));
				String apellidos = getCellValue(row.getCell(1));
				String documento = getCellValue(row.getCell(2));
				String tipoDoc = getCellValue(row.getCell(3));
				String email = getCellValue(row.getCell(4));
				String celular = getCellValue(row.getCell(5));
				String direccion = getCellValue(row.getCell(6));
				String cursoNombre = getCellValue(row.getCell(7)).trim();

				// VALIDACIÓN DE CURSO ==============================

				Curso curso = cursoService.findByNombreDelCurso(cursoNombre);

				if (curso == null && !cursoNombre.isEmpty()) {
					if (!cursosInexistentes.contains(cursoNombre)) {
						cursosInexistentes.add(cursoNombre);
					}
					continue; // No sigue procesando
				}

				// VALIDACIONES DE USUARIO ============================
				if (documento == null || documento.isEmpty()) {
					errores.add("Fila " + (i + 1) + ": Documento vacío");
					continue;
				}

				if (email == null || email.isEmpty()) {
					errores.add("Fila " + (i + 1) + ": Email vacío");
					continue;
				}

				if (usuarioService.findByDocumento(documento).isPresent()) {
					errores.add("Fila " + (i + 1) + ": Documento ya existe → " + documento);
					continue;
				}

				if (usuarioService.findByEmail(email).isPresent()) {
					errores.add("Fila " + (i + 1) + ": Email ya registrado → " + email);
					continue;
				}

				if (existsByDocumento(documento)) {
					errores.add("Fila " + (i + 1) + ": Estudiante ya existe → " + documento);
					continue;
				}

				// ============ SI TODO OK → PREPARAR ESTUDIANTE =================
				Usuario usuario = new Usuario();
				usuario.setNombres(nombres);
				usuario.setApellidos(apellidos);
				usuario.setDocumento(documento);
				usuario.setEmail(email);
				usuario.setPassword(documento); // Password por defecto

				Rol rolEst = rolService.findByTipoRol("ESTUDIANTE");
				usuario.setRol(rolEst);

				usuario = usuarioService.save(usuario);

				Estudiante est = new Estudiante();
				est.setNombres(nombres);
				est.setApellidos(apellidos);
				est.setDocumento(documento);
				est.setTipoDoc(tipoDoc);
				est.setEmail(email);
				est.setCelular(celular);
				est.setDireccion(direccion);
				est.setCurso(curso);
				est.setUsuario(usuario);
				est.setEstado(Estudiante.EstadoEstudiante.ACTIVO);
				est.setFoto("default.jpg");

				listaGuardar.add(est);
			}

			// 🚨 MOSTRAR ADVERTENCIA SI HAY CURSOS INEXISTENTES
			if (!cursosInexistentes.isEmpty()) {
				throw new RuntimeException("Los siguientes cursos no existen:\n" + String.join(", ", cursosInexistentes)
						+ "\nDebe crearlos antes de importar.");
			}

			// Guardar estudiantes válidos
			estudianteRepository.saveAll(listaGuardar);

		} catch (Exception e) {
			throw new RuntimeException("Error: " + e.getMessage());
		}

		return listaGuardar;
	}

	private String getCellValue(Cell cell) {
		if (cell == null)
			return "";
		if (cell.getCellType() == CellType.NUMERIC)
			return String.valueOf((long) cell.getNumericCellValue());
		return cell.getStringCellValue();
	}

	@Override
	public void guardarLista(List<Estudiante> lista) {
		estudianteRepository.saveAll(lista);
	}

	@Override
	public List<Estudiante> findByCursoId(Integer idCurso) {
		return estudianteRepository.findByCurso_IdCurso(idCurso);
	}

	@Override
	@Transactional
	public void cambiarCurso(Integer idEstudiante, Integer idCurso) {

		Estudiante est = estudianteRepository.findById(idEstudiante)
				.orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

		Curso curso = cursoRepository.findById(idCurso).orElseThrow(() -> new RuntimeException("Curso no encontrado"));

		// 🚨 VALIDAR ESTADO DEL CURSO
		if (curso.getEstado().name().equals("INACTIVO")) {
			throw new RuntimeException("Este curso está inactivo, no se puede asignar.");
		}

		est.setCurso(curso);
		estudianteRepository.save(est);
	}

	@Override
	public List<Estudiante> findByCurso(Integer idCurso) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Estudiante findByDocumento(String documento) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Estudiante findByUsuario(Usuario usuario) {
		return estudianteRepository.findTopByUsuarioOrderByIdEstudianteDesc(usuario).orElse(null);
	}

	public void actualizarEstudianteParcial(Integer id, Estudiante nuevo, MultipartFile file) {

		Estudiante actual = estudianteRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

		if (nuevo.getNombres() != null && !nuevo.getNombres().trim().isEmpty()) {
			actual.setNombres(nuevo.getNombres());
		}

		if (nuevo.getApellidos() != null && !nuevo.getApellidos().trim().isEmpty()) {
			actual.setApellidos(nuevo.getApellidos());
		}

		if (nuevo.getDocumento() != null && !nuevo.getDocumento().trim().isEmpty()) {
			actual.setDocumento(nuevo.getDocumento());
		}

		if (nuevo.getEmail() != null && !nuevo.getEmail().trim().isEmpty()) {
			actual.setEmail(nuevo.getEmail());
		}

		if (nuevo.getCelular() != null && !nuevo.getCelular().trim().isEmpty()) {
			actual.setCelular(nuevo.getCelular());
		}

		if (nuevo.getCurso() != null) {
			actual.setCurso(nuevo.getCurso());
		}

		if (file != null && !file.isEmpty()) {
			guardarFoto(actual, file);
		}

		estudianteRepository.save(actual);
	}

}
