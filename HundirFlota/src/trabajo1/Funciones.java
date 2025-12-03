package src.trabajo1;

import java.util.Arrays;

public class Funciones {

	public static void main(String[] args) {
		
		final	int filas=10;
		final	int columnas=10;

		char tablero[][]=crear_tablero(filas, columnas);
		int coordenada[]=coordenada_aleatoria(tablero);
/*		 int tamañolancha=1; //L
		 int tamañobuque=3; 	//B
		 int tamañoacorazado=4;	//Z
		 int tamañoportaavione=5;//P
*/
		
		muestra_tablero_completo(tablero);
		
		inserta_acorazado(tablero, null);
		
		muestra_tablero_completo(tablero);
		
		
	}
	public static char[][] crear_tablero(int filas, int columnas){
		
		char tablero[][]=new char [filas][columnas];
		char numero = '1';	
		char letra = 'A';
		
//		Poner número en fila superior		
		for (int y = 1; y < tablero.length; y++) {
			tablero[0][y]=numero;
			numero++;
		}
//		Poner letras en primera columna
		for (int x = 1; x < 10; x++) {
			tablero[x][0] = letra;  
			letra++;                  
		}
//		Llenar huecos		
		for (int i = 1; i < tablero.length; i++) {
			for (int j = 1; j < tablero.length; j++) {
				
				tablero[i][j] = '_';
			}
		}	
		return  tablero;
	}
	
	public static void muestra_tablero_completo(char[][] tablero) {
		
		for (int i = 0; i < tablero.length; i++) {
		    System.out.println(Arrays.toString(tablero[i]));
		}	
	}
	
	public static void insertar_barcos(char[][] tablero, int lanchas, int buques, int acorazados, int portaaviones) {
		
		
		
		
	}
	public static int[] coordenada_aleatoria(char[][] tablero) {
		int coordenada[]=new int [2];
		
		coordenada[0] = (int) (Math.random() * tablero.length);
		coordenada[1] = (int) (Math.random() * tablero[0].length);
		
		return coordenada;
	}

	public static void inserta_acorazado(char[][] tablero, int[] coordenada) {
		if (comprueba_inserta_acorazado(tablero,coordenada)){
				for(int i=0;i<4;i++) {
					tablero [coordenada[1]][coordenada[1+i]]='Z';
				}	
		}

		
		
	}
	
	
	public static boolean comprueba_inserta_acorazado(char[][] tablero, int[] coordenada) {
		
		boolean cabe=true;
		for (int i=0; i<4; i++) {
			if(tablero[coordenada[0]][coordenada[1]+i]!='_') {
				cabe=false;
			}
		}
		
		return	cabe;
			
		
		

	}
	



	}
	
	


