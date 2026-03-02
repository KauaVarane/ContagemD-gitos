/*
 * Crie uma função recursiva que exiba a quan�dade de dígitos de um número inteiro passado como
parâmetro:
O código deve trazer como comentários:
A condição de parada
Como escrever a função para o termo n em função do termo anterior
 */

package Controller;

public class DigitosController 
{
	public DigitosController() 
	{
		super();
	}
	
	public int contarDigitos(int numero) 
	{
		// Tratamento para número negativo
		if (numero < 0) 
		{
			numero = numero * -1;
		}
		// Condição de parada:
		// Quando o número for menor que 10, significa que ele possui apenas 1 dígito
		if (numero < 10) 
		{
			return 1;
		}
		else 
		{
			// Termo n em função do termo anterior:
			// A quantidade de dígitos do número é 1 + a quantidade de dígitos do número dividido por 10
			return 1 + contarDigitos(numero / 10);
		}
	}
}