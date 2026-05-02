import java.util.Scanner;
class UserInputSeries{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter starting range :");
		int s = sc.nextInt();
		System.out.println("Enter ending range :");
		int e = sc.nextInt();
		if(s<e){
			System.out.print("Forward Series from "+s+" to "+e+" : ");
			for (int i=s;i<=e ;i++) {
				System.out.print(" "+i);
			}
		}
		else if(s>e){
			System.out.println();
			System.out.print("Backward Series from "+s+" to "+e+" : ");
			for (int i = s; i >= e; i--) {
				System.out.print(" "+i);
			}
		}
		else{
			System.out.println("Enter valid range");
		}
	}
}