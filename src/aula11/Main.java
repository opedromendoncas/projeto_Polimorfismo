package aula11;


public class Main {

	public static void main(String[] args) {
		Carro carro = new Carro();
		Moto moto = new Moto();
		
		carro.setPlaca("HKQ-1J11");
		carro.setCor("prata");
		carro.setModelo("Logan");
		carro.setQtdPortas(4);
		carro.setHorarioEntrada("19:00");
		carro.calcularPreco(3);
		
		moto.setPlaca("QHD-1892");
		moto.setCor("verde");
		moto.setModelo("Ninja");
		moto.setHorarioEntrada("19:00");
		moto.calcularPreco(3);
		

	}
	
	

}
