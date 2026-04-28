package heranca;

public class Moto extends Veiculo {
	@Override
	public void calcularPreco(int qtdHoras) {
		// TODO Auto-generated method stub
		super.calcularPreco(qtdHoras);
		int calc = qtdHoras * 10;
		System.out.println("O valor a pagar para o modelo: "+" é: R$" + calc);
		
	}

	}
     

