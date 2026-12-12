// PROYECTO FINAL DE ALGORITMOS - HANSEL DANIEL - MAFE ORTEGA - EDISON BAUTISTA

Proceso BibliotecaCRUD
	// DEFINICION VARIABLES
	Definir codigo, year, cantidad Como Entero;
	Definir titulo, autor Como Caracter;
	Dimension codigo[50], titulo[50], autor[50], year[50], cantidad[50];

	Definir total, opc, i, pos, codBuscado Como Entero;
	Definir existe Como Logico;
	Definir resp Como Caracter;

	total <- 0;
	opc <- 0;

	// MENU PRINCIPAL
	Repetir
		Borrar Pantalla;
		Escribir "==================================";
		Escribir " SISTEMA DE GESTION DE BIBLIOTECA ";
		Escribir "==================================";
		Escribir "1. Registrar libro";
		Escribir "2. Consultar libro";
		Escribir "3. Modificar libro";
		Escribir "4. Eliminar libro";
		Escribir "5. Listado general";
		Escribir "6. Salir";
		Escribir "==================================";
		Escribir Sin Saltar "Seleccione una opcion: ";
		Leer opc;
		Escribir "";

		Segun opc Hacer
			// ---------- 1. REGISTRAR -------------
			1:
				Escribir "--- REGISTRAR LIBRO ---";
				Si total >= 50 Entonces
					Escribir "La biblioteca esta llena (maximo 50 libros).";
				SiNo
					Escribir Sin Saltar "Codigo del libro: ";
					Leer codBuscado;

					existe <- Falso;
					Para i <- 1 Hasta total Con Paso 1 Hacer
						Si codigo[i] = codBuscado Entonces
							existe <- Verdadero;
						FinSi
					FinPara

					Si existe Entonces
						Escribir "Ya existe un libro con ese codigo.";
					SiNo
						total <- total + 1;
						codigo[total] <- codBuscado;
						Escribir Sin Saltar "Titulo: ";
						Leer titulo[total];
						Escribir Sin Saltar "Autor: ";
						Leer autor[total];
						Escribir Sin Saltar "Año de publicacion: ";
						Leer year[total];
						Escribir Sin Saltar "Cantidad de ejemplares: ";
						Leer cantidad[total];
						Escribir "Libro registrado correctamente.";
					FinSi
				FinSi
				Esperar Tecla;
			// ---------- 2. CONSULTAR -------------
			2:
				Escribir "--- CONSULTAR LIBRO ---";
				Si total = 0 Entonces
					Escribir "No hay libros registrados.";
				SiNo
					Escribir Sin Saltar "Codigo del libro a consultar: ";
					Leer codBuscado;

					pos <- 0;
					Para i <- 1 Hasta total Con Paso 1 Hacer
						Si codigo[i] = codBuscado Entonces
							pos <- i;
						FinSi
					FinPara

					Si pos = 0 Entonces
						Escribir "Libro no encontrado.";
					SiNo
						Escribir "Codigo: ", codigo[pos];
						Escribir "Titulo: ", titulo[pos];
						Escribir "Autor: ", autor[pos];
						Escribir "Año: ", year[pos];
						Escribir "Cantidad: ", cantidad[pos];
					FinSi
				FinSi
				Esperar Tecla;
			// ---------- 3. MODIFICAR -------------
			3:
				Escribir "--- MODIFICAR LIBRO ---";
				Si total = 0 Entonces
					Escribir "No hay libros registrados.";
				SiNo
					Escribir Sin Saltar "Codigo del libro a modificar: ";
					Leer codBuscado;

					pos <- 0;
					Para i <- 1 Hasta total Con Paso 1 Hacer
						Si codigo[i] = codBuscado Entonces
							pos <- i;
						FinSi
					FinPara

					Si pos = 0 Entonces
						Escribir "Libro no encontrado.";
					SiNo
						Escribir "Datos actuales: ", titulo[pos], " - ", autor[pos], " - ", year[pos], " - ", cantidad[pos];

						Escribir "Ingrese los nuevos datos:";
						Escribir Sin Saltar "Nuevo titulo: ";
						Leer titulo[pos];
						Escribir Sin Saltar "Nuevo autor: ";
						Leer autor[pos];
						Escribir Sin Saltar "Nuevo año: ";
						Leer year[pos];
						Escribir Sin Saltar "Nueva cantidad: ";
						Leer cantidad[pos];
						Escribir "Libro modificado correctamente.";
					FinSi
				FinSi
				Esperar Tecla;
			// ---------- 4. ELIMINAR -------------
			4:
				Escribir "--- ELIMINAR LIBRO ---";
				Si total = 0 Entonces
					Escribir "No hay libros registrados. ";
				SiNo
					Escribir Sin Saltar "Codigo del libro a eliminar: ";
					Leer codBuscado;

					pos <- 0;
					Para i <- 1 Hasta total Con Paso 1 Hacer
						Si codigo[i] = codBuscado Entonces
							pos <- i;
						FinSi
					FinPara

					Si pos = 0 Entonces
						Escribir "Libro no encontrado. ";
					SiNo
						Escribir "Libro: ", titulo[pos], " de ", autor[pos];
						Escribir Sin Saltar "Desea eliminarlo? (S/N): ";
						Leer resp;
						Si resp = "S" O resp = "s" Entonces
							Para i <- pos Hasta total - 1 Con Paso 1 Hacer
								codigo[i] <- codigo[i + 1];
								titulo[i] <- titulo[i + 1];
								autor[i] <- autor[i + 1];
								year[i] <- year[i + 1];
								cantidad[i] <- cantidad[i + 1];
							FinPara
							total <- total - 1;
							Escribir "Libro eliminado correctamente. ";
						SiNo
							Escribir "Eliminacion cancelada.";
						FinSi
					FinSi
				FinSi
				Esperar Tecla;
			// ---------- 5. LISTADO GENERAL -------------
			5:
				Escribir "--- LISTADO GENERAL ---";
				Si total = 0 Entonces
					Escribir "No hay libros registrados.";
				SiNo
					Escribir "Codigo | Titulo | Autor | Año | Cantidad";
					Escribir "--------------------------------------------";
					Para i <- 1 Hasta total Con Paso 1 Hacer
						Escribir codigo[i], " | ", titulo[i], " | ", autor[i], " | ", year[i], " | ", cantidad[i];
					FinPara
					Escribir "--------------------------------------------";
					Escribir "Total de libros: ", total;
				FinSi
				Esperar Tecla;
			// ---------- 6. SALIR -------------
			6:
				Escribir "Gracias por usar el sistema. Hasta pronto. ";
			De Otro Modo:
				Escribir "Opcion invalida. Intente nuevamente";
				Esperar Tecla;
		FinSegun
	Hasta Que opc = 6
FinProceso
