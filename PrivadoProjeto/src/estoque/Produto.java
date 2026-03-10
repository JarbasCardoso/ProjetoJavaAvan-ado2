package estoque;
public class Produto {
	private String nome;
	private double preço;
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public double getPreço() {
		return preço;
	}
	public void setPreço(double preço) {
		if(preço>=0) {
			this.preço = preço;
	} else {
		System.out.println("Alerta:Preço inválido detectado ! ");
	}
	}
	public int getQuantidade() {
		return quantidade;
	}
	public void setQuantidade(int quantidade) {
		if (quantidade>=0) {
			this.quantidade = quantidade;
		}
	}
	
		
	
	private int quantidade;
	
	
}
