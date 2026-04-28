package heranca;

public class Main {

	public static void main(String[] args) {
		Carro carro = new Carro();
		Moto moto = new Moto(); 
				
		carro.setPlaca("ABC0D12");
		carro.setCor("preto");
		carro.setModelo("creta");
		carro.setQtdPortas(4);
		carro.setHorarioEntrada("19:20");
		carro.calcularPreco(3); 

		moto.setPlaca("FGA0G12");
		moto.setCor("Verde");
		moto.setModelo("Ninja");
		moto.setHorarioEntrada("20:00");
		moto.calcularPreco(3);
		
	}

}
