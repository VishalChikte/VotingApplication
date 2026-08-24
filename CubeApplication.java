import java.util.*;
class Cube{
	int no;
	Scanner sc=new Scanner(System.in);
	void setValue()
{
	System.out.println("Enter number from keyword");
	no=sc.nextInt();
}
	int getResult()
{
	return no*no*no;
}
}
public class CubeApplication{
	public static void main(String[] args)
	{
		Cube c= new Cube(); 
		c.setValue();
		int result= c.getResult();
		System.out.println("Cube is "+(result));
		}
	}