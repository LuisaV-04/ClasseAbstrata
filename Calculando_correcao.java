package ClasseAbstrata;

public class Calculando_correcao implements Calculos_correcao{
	
		@Override
		public double som(double a, double b){
			return a + b;
		}
		
		@Override
		public double sub(double a, double b) {
			return a - b;
		}
		
		@Override
		public double mult(double a, double b) {
			return a * b;
		}
		
		@Override
		public int div(int c, int d) {
			return c / d;
		}
		
		@Override
		public int exp(int a, int b) {
			return a^b;
		}
	}