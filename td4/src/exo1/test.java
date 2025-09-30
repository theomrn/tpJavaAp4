package exo1;

public class test {
	public static void main(String[] args) {
		Rectangle rectangle1 = new Rectangle();
		rectangle1.SetLongueur(2);
		rectangle1.SetLargeur(1);
		System.out.println(rectangle1.calculeAir());
		System.out.println(rectangle1.calculePerimetre());
		System.out.println(rectangle1.estCarre());
		System.out.println();
		
		Rectangle rectangle2 = new Rectangle();
		rectangle2.SetLongueur(3.4);
		rectangle2.SetLargeur(0.5);
		System.out.println(rectangle2.calculeAir());
		System.out.println(rectangle2.calculePerimetre());
		System.out.println(rectangle2.estCarre());
		System.out.println();
		
		Rectangle rectangle3 = new Rectangle();
		rectangle3.SetLongueur(1.5);
		rectangle3.SetLargeur(1.5);
		System.out.println(rectangle3.calculeAir());
		System.out.println(rectangle3.calculePerimetre());
		System.out.println(rectangle3.estCarre());	
	}
}
