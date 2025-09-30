package exo1;

public class Jeton {
	private String content;
	
	public Jeton(String content) {
		this.content = content;
	}
	
	public String getContent() {
		return this.content;
	}
	
	public String toString() {
		return "content : " + this.content;
	}
	
	public boolean equals(Jeton otherJeton) {
		return this.content.equals(otherJeton.getContent());
	}
}
