import java.util.Scanner;

public class Contador {

	public static void main(String[] args) {

		Scanner terminal = new Scanner(System.in);

		System.out.println("Digite o primeiro parâmetro");
		int parametroUm = terminal.nextInt();

		System.out.println("Digite o segundo parâmetro");
		int parametroDois = terminal.nextInt();

		try {

			contar(parametroUm, parametroDois);

		} catch (ParametrosException e) {

			System.out.println(e.getMessage());
		}

		terminal.close();
	}

	static void contar(int parametroUm, int parametroDois) throws ParametrosException {

		if (parametroUm > parametroDois) {
			throw new ParametrosException();
		}

		int contagem = parametroDois - parametroUm;

		for (int i = 1; i <= contagem; i++) {

			System.out.println("Imprimindo o número " + i);
		}
	}
}
