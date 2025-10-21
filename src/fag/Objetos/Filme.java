package fag.Objetos;

public class Filme {
	private String titulo;
	private double avaliacao;
	
	public String getTitulo() {return titulo;}
	public double getAvaliacao() {return avaliacao;}
	
	public Filme() {
		
	}
	
	public Filme(String titulo, double avaliacao) {
		setTitulo(titulo);
		setAvaliacao(avaliacao);
	}
	
	public void setTitulo(String titulo) {
		if(titulo!=null && !titulo.isBlank()) {
			this.titulo=titulo;
		}
	}
	public void setAvaliacao(double avaliacao) {
		if(avaliacao>=0 && avaliacao<=5 ) {
			this.avaliacao=avaliacao;
		}
	}
	
	public String exibir() {
		
		return("O titulo do filme e "+titulo+ " e tem uma avaliacao de "+avaliacao);
		
	}
}
