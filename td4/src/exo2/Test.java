package exo2;

public class Test {
		private int difficulte;
		private String aptitude;
		
		public boolean passe(De de) {
			int result = de.jette();
			if (result == 1) {
				System.out.println("Échec criHque ! Un dragon passe par là et vous rôHt sur\n"
				+ "place, vous et vos compagnons");
				return false;
			}
			else if (result == 20) {
				System.out.println("Réussite épique ! Vous trouvez au milieu du pont un\n"
				+ "squele6e avec une épée en or ");
				return true;
			}
			else if (result > difficulte) {
				System.out.println("Vous traversez sans\n"
				+ "encombre");
				return true;
			}
			else { 
				System.out.println("Vous tombez. Faites un jet de sauvegarde.");
				return false;
			}
		}
		
		public int getDifficulte() {
			return difficulte;
		}

		public void setDifficulte(int difficulte) {
			this.difficulte = difficulte;
		}

		public String getAptitude() {
			return aptitude;
		}

		public void setAptitude(String aptitude) {
			this.aptitude = aptitude;
		}
	}
