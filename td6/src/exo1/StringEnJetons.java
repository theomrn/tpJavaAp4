package exo1;

public class StringEnJetons {
	private String chaineCarractere;
	private int prochainCaractereALire;

	public String getChaineCarractere() {
		return chaineCarractere;
	}

	public void setChaineCarractere(String chaineCarractere) {
		this.chaineCarractere = chaineCarractere;
	}
	
	public void avanceJusquAuProchainCaractereNonEspace() {
		if (chaineCarractere == null || chaineCarractere.isEmpty()) {
			prochainCaractereALire = -1; 
			return;
	    }

		while (prochainCaractereALire < chaineCarractere.length() && chaineCarractere.charAt(prochainCaractereALire) == ' ') {
            prochainCaractereALire++;
        }
	}
	
	public void renitialiser() {
		this.prochainCaractereALire = 0;
		avanceJusquAuProchainCaractereNonEspace();
	}
	
	public StringEnJetons(String chaineCarractere) {
		this.chaineCarractere = chaineCarractere;
		renitialiser();
	}
	
	public Jeton prochainJeton() {
	    avanceJusquAuProchainCaractereNonEspace();

	    if (prochainCaractereALire == -1 || prochainCaractereALire >= chaineCarractere.length()) {
	        return null;
	    }

	    int debut = prochainCaractereALire;
	    int fin = debut;

	    while (fin < chaineCarractere.length() &&
	           !Character.isWhitespace(chaineCarractere.charAt(fin))) {
	        fin++;
	    }

	    String token = chaineCarractere.substring(debut, fin);

	    prochainCaractereALire = fin;

	    return new Jeton(token);
	}
}
