
  import java.util.Locale;
import java.util.Scanner;
  
public class CalculadoraPR {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		
		// 1. Entrada de dados
		
		System.out.println("Digite o nome do exercício: ");
		String exercicio = sc.nextLine();
		
		System.out.println("Digite seu PR atual (Carga Máxima) em KG: ");
		double cargaMaxima = sc.nextDouble();
		
		// 2. Processamento de dados
		
	System.out.println("\n--- TABELA DE PERCENTUAIS ---");
	for (int percentual = 40; percentual <= 100; percentual += 5) {
		double cargaCalculada = (percentual / 100.0) * cargaMaxima;
		
		// 3. saida de dados
		
		System.out.printf("%d%% do PR: %.2f KG%n", percentual, cargaCalculada);
		
		
	}
			
		
		
		
		
		sc.close();
	}

}
