/**
 * Template Name: MySchool
 * Template URL: https://bootstrapmade.com/myschool-bootstrap-school-template/
 * Updated: Jul 28 2025 with Bootstrap v5.3.7
 * Author: BootstrapMade.com
 * License: https://bootstrapmade.com/license/
 */

(function() {
	"use strict";

	/**
	 * Apply .scrolled class to the body as the page is scrolled down
	 */
	function toggleScrolled() {
		const selectBody = document.querySelector("body");
		const selectHeader = document.querySelector("#header");
		if (
			!selectHeader.classList.contains("scroll-up-sticky") &&
			!selectHeader.classList.contains("sticky-top") &&
			!selectHeader.classList.contains("fixed-top")
		)
			return;
		window.scrollY > 100
			? selectBody.classList.add("scrolled")
			: selectBody.classList.remove("scrolled");
	}

	document.addEventListener("scroll", toggleScrolled);
	window.addEventListener("load", toggleScrolled);

	/**
	 * Mobile nav toggle
	 */
	const mobileNavToggleBtn = document.querySelector(".mobile-nav-toggle");

	function mobileNavToogle() {
		document.querySelector("body").classList.toggle("mobile-nav-active");
		mobileNavToggleBtn.classList.toggle("bi-list");
		mobileNavToggleBtn.classList.toggle("bi-x");
	}
	if (mobileNavToggleBtn) {
		mobileNavToggleBtn.addEventListener("click", mobileNavToogle);
	}

	/**
	 * Hide mobile nav on same-page/hash links
	 */
	document.querySelectorAll("#navmenu a").forEach((navmenu) => {
		navmenu.addEventListener("click", () => {
			if (document.querySelector(".mobile-nav-active")) {
				mobileNavToogle();
			}
		});
	});

	/**
	 * Toggle mobile nav dropdowns
	 */
	document.querySelectorAll(".navmenu .toggle-dropdown").forEach((navmenu) => {
		navmenu.addEventListener("click", function(e) {
			e.preventDefault();
			this.parentNode.classList.toggle("active");
			this.parentNode.nextElementSibling.classList.toggle("dropdown-active");
			e.stopImmediatePropagation();
		});
	});

	/**
	 * Scroll top button
	 */
	let scrollTop = document.querySelector(".scroll-top");

	function toggleScrollTop() {
		if (scrollTop) {
			window.scrollY > 100
				? scrollTop.classList.add("active")
				: scrollTop.classList.remove("active");
		}
	}

	if (scrollTop) {
		scrollTop.addEventListener("click", (e) => {
			e.preventDefault();
			window.scrollTo({
				top: 0,
				behavior: "smooth",
			});
		});

		window.addEventListener("load", toggleScrollTop);
		document.addEventListener("scroll", toggleScrollTop);
	}

	/**
	 * Init swiper sliders
	 */
	function initSwiper() {
		document.querySelectorAll(".init-swiper").forEach(function(swiperElement) {
			let config = JSON.parse(
				swiperElement.querySelector(".swiper-config").innerHTML.trim()
			);

			if (swiperElement.classList.contains("swiper-tab")) {
				initSwiperWithCustomPagination(swiperElement, config);
			} else {
				new Swiper(swiperElement, config);
			}
		});
	}

	window.addEventListener("load", initSwiper);

	/**
	 * Initiate Pure Counter
	 */
	if (typeof PureCounter !== 'undefined') {
		new PureCounter();
	}

	//------------------------------------------------------------------
	// Carrusel - Versión Mejorada
	//------------------------------------------------------------------
	function initHeroSlider() {
		const heroSlider = document.querySelector(".hero-slider");
		const slides = document.querySelectorAll(".slider-item");
		const indicators = document.querySelectorAll(".slider-indicator");
		const slideCounter = document.querySelector(".slide-counter");

		if (slides.length === 0 || !heroSlider) return;

		let currentSlide = 0;
		let slideInterval;
		const slideDuration = 5000; // 5 segundos

		updateSlideCounter();

		function goToSlide(index) {
			slides[currentSlide].classList.remove("slider-active");
			indicators[currentSlide].classList.remove("active");
			currentSlide = index;
			if (currentSlide < 0) currentSlide = slides.length - 1;
			if (currentSlide >= slides.length) currentSlide = 0;
			slides[currentSlide].classList.add("slider-active");
			indicators[currentSlide].classList.add("active");
			heroSlider.style.transform = `translateX(-${currentSlide * 100}%)`;
			updateSlideCounter();
		}

		function nextSlide() {
			goToSlide(currentSlide + 1);
		}

		function updateSlideCounter() {
			if (slideCounter) {
				slideCounter.textContent = `${currentSlide + 1} / ${slides.length}`;
			}
		}

		function startSlideShow() {
			slideInterval = setInterval(nextSlide, slideDuration);
		}

		function stopSlideShow() {
			clearInterval(slideInterval);
		}

		indicators.forEach((indicator) => {
			indicator.addEventListener("click", function() {
				const slideIndex = parseInt(this.getAttribute("data-slide"));
				stopSlideShow();
				goToSlide(slideIndex);
				startSlideShow();
			});
		});

		heroSlider.addEventListener("mouseenter", stopSlideShow);
		heroSlider.addEventListener("mouseleave", startSlideShow);

		startSlideShow();
	}

	//------------------------------------------------------------------
	// NAVMENU 
	//------------------------------------------------------------------

	function initNavMenu() {
		const navLinks = document.querySelectorAll(".navmenu a");
		const line = document.querySelector(".navmenu .line");
		const dropdownToggle = document.querySelector('.dropdown-toggle');
		const dropdownMenu = document.querySelector('.dropdown-menu');
		const navmenu = document.querySelector('.navmenu');

		if (navLinks.length === 0 || !line) return;

		let activeLink = null;
		let hoverTimeout;
		let isHovering = false;

		// Función mejorada para detectar la página actual
		function getCurrentPage() {
			const path = window.location.pathname;
			let page = path.split("/").pop();

			// Casos especiales para la página de inicio
			if (page === '' || page === 'index.html' || path.endsWith('/') || path.includes('index.html')) {
				return 'index.html';
			}
			return page;
		}

		// Inicializar la línea de neón
		function initNeonLine() {
			moveLine(activeLink, false); // Sin animación al inicializar
		}

		// Mover la línea de neón
		function moveLine(targetLink, animate = true) {
			if (!targetLink) return;

			if (animate) {
				line.style.transition = 'all 0.4s cubic-bezier(0.4, 0, 0.2, 1)';
			} else {
				line.style.transition = 'none';
			}

			const rect = targetLink.getBoundingClientRect();
			const navRect = targetLink.closest('.navmenu').getBoundingClientRect();

			line.style.left = (rect.left - navRect.left) + "px";
			line.style.width = rect.width + "px";
			line.style.opacity = "1";
		}

		// Regresar la línea al enlace activo
		function returnToActiveLink() {
			if (hoverTimeout) clearTimeout(hoverTimeout);
			isHovering = false;

			hoverTimeout = setTimeout(() => {
				if (!isHovering && activeLink) {
					moveLine(activeLink, true);
				}
			}, 100);
		}

		// Funcionalidad del menú desplegable
		if (dropdownToggle && dropdownMenu) {
			dropdownToggle.addEventListener('click', function(e) {
				e.preventDefault();
				e.stopPropagation();
				dropdownMenu.classList.toggle('show');
			});

			document.addEventListener('click', function(e) {
				if (!dropdownToggle.contains(e.target) && !dropdownMenu.contains(e.target)) {
					dropdownMenu.classList.remove('show');
				}
			});

			const dropdownItems = document.querySelectorAll('.dropdown-item');
			dropdownItems.forEach(item => {
				item.addEventListener('click', function() {
					dropdownMenu.classList.remove('show');
				});
			});
		}

		// Navegación principal - DETECCIÓN MEJORADA
		const currentPage = getCurrentPage();
		console.log('Página actual:', currentPage); // Para debug

		// Primero, quitar la clase active de todos los enlaces
		navLinks.forEach(link => {
			link.classList.remove('active');
		});

		// Luego, encontrar y activar el enlace correcto
		navLinks.forEach(link => {
			const href = link.getAttribute('href');
			const linkPage = href.split("/").pop(); // Obtener solo el nombre del archivo

			console.log('Comparando:', linkPage, 'con', currentPage); // Para debug

			// Verificar si este enlace corresponde a la página actual
			if (linkPage === currentPage) {
				link.classList.add('active');
				activeLink = link;
				console.log('Enlace activo encontrado:', href); // Para debug
			}

			// Manejar clics en los enlaces
			if (!link.classList.contains('dropdown-toggle')) {
				link.addEventListener('click', function() {
					if (this.getAttribute('href') === '#') return;

					// Remover active de todos los enlaces
					navLinks.forEach(l => l.classList.remove('active'));

					// Agregar active al enlace clickeado
					this.classList.add('active');
					activeLink = this;

					console.log('Enlace clickeado y activado:', this.getAttribute('href')); // Para debug
					moveLine(activeLink, true);
				});

				// Efectos hover
				link.addEventListener('mouseenter', function() {
					if (hoverTimeout) clearTimeout(hoverTimeout);
					isHovering = true;
					moveLine(this, true);
				});

				link.addEventListener('mouseleave', function() {
					returnToActiveLink();
				});
			}
		});

		// Si no se encontró un enlace activo, usar el primero
		if (!activeLink && navLinks.length > 0) {
			activeLink = navLinks[0];
			activeLink.classList.add('active');
			console.log('Usando primer enlace como activo por defecto');
		}

		// Regresar al activo cuando el mouse sale del menú completo
		if (navmenu) {
			navmenu.addEventListener('mouseenter', function() {
				isHovering = true;
			});

			navmenu.addEventListener('mouseleave', function() {
				returnToActiveLink();
			});
		}

		// Manejar redimensionamiento
		window.addEventListener('resize', function() {
			if (activeLink) {
				moveLine(activeLink, false);
			}
		});

		// Inicializar
		if (activeLink) {
			initNeonLine();
		}
	}
	//------------------------------------------------------------------
	// Menú Flotante con Funcionalidades (FINAL CON T+ / T-)
	//------------------------------------------------------------------
	function initFloatingMenu() {
		const mainFab = document.getElementById("mainFab");
		const floatingMenu = document.getElementById("floatingMenu");
		const darkModeToggle = document.getElementById("darkModeToggle");
		const increaseBtn = document.getElementById("fontSizeIncrease");
		const decreaseBtn = document.getElementById("fontSizeDecrease");
		const body = document.body;

		// NUEVO: Guardar las imágenes de fondo originales del slider al cargar
		const originalBackgrounds = {}; // Objeto para almacenar las imágenes originales
		document.querySelectorAll('.slider-item').forEach((item, index) => {
			originalBackgrounds[index] = item.style.backgroundImage; // Guarda el inline style original
		});

		// Función para aplicar/reaplicar las imágenes originales
		function applyOriginalBackgrounds() {
			document.querySelectorAll('.slider-item').forEach((item, index) => {
				if (originalBackgrounds[index]) {
					item.style.backgroundImage = originalBackgrounds[index]; // Re-aplica la imagen original
					item.style.backgroundColor = 'transparent'; // Asegura fondo transparente
					item.style.backgroundSize = 'cover';
					item.style.backgroundPosition = 'center center';
					item.style.backgroundRepeat = 'no-repeat';
				}
			});
		}

		// Inicializa el menú flotante
		if (mainFab && floatingMenu) {
			mainFab.addEventListener("click", () => {
				floatingMenu.classList.toggle("active");
			});
		}

		// Inicializa el modo oscuro
		if (darkModeToggle) {
			// Verifica el estado del tema al cargar
			if (localStorage.getItem("theme") === "dark") {
				body.classList.add("dark-mode");
				// NUEVO: Re-aplica imágenes si se carga en dark mode
				applyOriginalBackgrounds();
			}

			darkModeToggle.addEventListener("click", () => {
				body.classList.toggle("dark-mode");
				if (body.classList.contains("dark-mode")) {
					localStorage.setItem("theme", "dark");
					// NUEVO: Re-aplica las imágenes originales al entrar en dark mode
					applyOriginalBackgrounds();
				} else {
					localStorage.setItem("theme", "light");
					// Opcional: Limpia estilos forzados al salir (las imágenes inline ya están ahí)
					document.querySelectorAll('.slider-item').forEach(item => {
						item.style.backgroundColor = ''; // Restaura a CSS base si es necesario
					});
				}
			});
		}

		// --------------------------------------------------------------
		// Funcionalidad de tamaño de texto
		// --------------------------------------------------------------
		let currentFontSize = 16;
		const minFontSize = 12;
		const maxFontSize = 24;

		function applyFontSize() {
			document.querySelectorAll('body *:not(.floating-container *)').forEach(el => {
				el.style.fontSize = currentFontSize + "px";
			});
		}

		if (increaseBtn) {
			increaseBtn.addEventListener("click", () => {
				if (currentFontSize < maxFontSize) {
					currentFontSize += 1;
					applyFontSize();
				}
			});
		}

		if (decreaseBtn) {
			decreaseBtn.addEventListener("click", () => {
				if (currentFontSize > minFontSize) {
					currentFontSize -= 1;
					applyFontSize();
				}
			});
		}
	}

	// ============================
	// Preloader (con más tiempo de visualización)
	// ============================
	window.addEventListener('load', function() {
		const preloader = document.getElementById('preloader');
		if (preloader) {
			setTimeout(() => {
				preloader.classList.add('hidden');
				setTimeout(() => {
					preloader.remove();
				}, 500);
			}, 1000);
		}
	});
	//------------------------------------------------------------------
	// Inicializar todos los componentes cuando el DOM esté listo
	//------------------------------------------------------------------
	document.addEventListener("DOMContentLoaded", function() {
		initHeroSlider();
		initNavMenu();
		initFloatingMenu();
	});

	//------------------------------------------------------------------
	// Boton Hamburguesa header
	//------------------------------------------------------------------


	document.addEventListener('DOMContentLoaded', function() {
		const mobileNavToggle = document.querySelector('.mobile-nav-toggle');
		const navMenu = document.getElementById('navmenu');
		const body = document.body;

		// Si no existen los elementos, no ejecutes nada
		if (!mobileNavToggle || !navMenu) {
			return;
		}

		// Crear overlay para el menú móvil
		const overlay = document.createElement('div');
		overlay.className = 'navmenu-overlay';
		document.body.appendChild(overlay);

		// Evento de abrir/cerrar menú
		mobileNavToggle.addEventListener('click', function() {
			const isExpanded = this.getAttribute('aria-expanded') === 'true';

			this.setAttribute('aria-expanded', !isExpanded);
			navMenu.setAttribute('data-visible', !isExpanded);

			if (!isExpanded) {
				overlay.classList.add('active');
				body.style.overflow = 'hidden'; // evita scroll en body
			} else {
				overlay.classList.remove('active');
				body.style.overflow = '';
			}
		});

		// Cerrar menú al hacer click en overlay
		overlay.addEventListener('click', function() {
			mobileNavToggle.setAttribute('aria-expanded', 'false');
			navMenu.setAttribute('data-visible', 'false');
			overlay.classList.remove('active');
			body.style.overflow = '';
		});

		// Cerrar menú al hacer click en un enlace del nav
		navMenu.addEventListener('click', function(e) {
			if (e.target.tagName === 'A') {
				mobileNavToggle.setAttribute('aria-expanded', 'false');
				navMenu.setAttribute('data-visible', 'false');
				overlay.classList.remove('active');
				body.style.overflow = '';
			}
		});

		// Resetear menú si cambia el tamaño de la pantalla
		window.addEventListener('resize', function() {
			if (window.innerWidth > 991) {
				mobileNavToggle.setAttribute('aria-expanded', 'false');
				navMenu.setAttribute('data-visible', 'false');
				overlay.classList.remove('active');
				body.style.overflow = '';
			}
		});
	});
})();

//------------------------------------------------------------------
// Himno
//------------------------------------------------------------------

(() => {
	const audio = document.getElementById('himnoAudio');
	const status = document.getElementById('audioStatus');

	function setStatus(s) {
		if (status) status.textContent = s;
		console.log('[HIMNO]', s);
	}

	// Eventos útiles para depuración
	audio.addEventListener('loadedmetadata', () => setStatus('metadata cargado — duración: ' + (isNaN(audio.duration) ? '??' : Math.round(audio.duration) + 's')));
	audio.addEventListener('canplay', () => setStatus('canplay — listo para reproducir'));
	audio.addEventListener('canplaythrough', () => setStatus('canplaythrough'));
	audio.addEventListener('play', () => setStatus('reproduciendo'));
	audio.addEventListener('pause', () => setStatus('pausado'));
	audio.addEventListener('error', () => {
		const err = audio.error;
		console.error('[HIMNO] Audio error object:', err);
		let msg = 'Error al reproducir';
		if (err) {
			switch (err.code) {
				case err.MEDIA_ERR_ABORTED: msg = 'Abortado';
					break;
				case err.MEDIA_ERR_NETWORK: msg = 'Error de red al cargar';
					break;
				case err.MEDIA_ERR_DECODE: msg = 'Error al decodificar el audio';
					break;
				case err.MEDIA_ERR_SRC_NOT_SUPPORTED: msg = 'Formato no soportado o ruta inválida';
					break;
				default: msg = 'Error desconocido';
			}
		}
		setStatus(msg + ' — ver consola');
	});


	// Si el control no responde al click visual, detectamos si algo captura clicks dentro del audio
	document.addEventListener('click', (e) => {
		const rect = audio.getBoundingClientRect();
		if (e.clientX >= rect.left && e.clientX <= rect.right && e.clientY >= rect.top && e.clientY <= rect.bottom) {
			console.log('[HIMNO] Click dentro del audio — target:', e.target);
		}
	}, true);
})();
