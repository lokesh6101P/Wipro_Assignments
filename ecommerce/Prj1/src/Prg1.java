import java.util.Scanner;

public class Prg1 {
	
	public int devide(int x,int y) {
		if(y==0) {
			throw new ArithmeticException("Number cannot devide by zero");
		}
		else {
			return x/y;
		}
	}

	public static void main(String[] args) throws ArithmeticException {
		Scanner sc = new Scanner(System.in);
		System.out.println("First no");
		int a = sc.nextInt();
		System.out.println("Second no");
		int b = sc.nextInt();
		
		Prg1 p = new Prg1();
		
		int result = p.devide(a, b);
		System.out.println(result);

	}

}
