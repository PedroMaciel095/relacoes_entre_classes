package RelacoesEntreClasses;

public class MainComposto {
	
	public void main (String[] args) {
		Pessoa pessoa = new Pessoa ("João" , 80);
		
		System.out.println(pessoa.getNome() + " tem uma média de " + pessoa.getCoracao() + "batimentos");
	}

}
