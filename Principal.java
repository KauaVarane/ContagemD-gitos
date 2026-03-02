package View;

import Controller.DigitosController;

public class Principal 
{
	public static void main(String[] args) 
	{
		DigitosController digitosController = new DigitosController();
		int numero = 12345;
		int resultado = digitosController.contarDigitos(numero);
		System.out.println("Quantidade de dígitos: " + resultado);
	}
}