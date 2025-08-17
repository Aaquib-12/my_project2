package Arrays;

public class Array1 {

	public static void main(String[] args) {
int a[] = {10,20,30,40,50};
System.out.println(a[2*2-1]);
System.out.println(a[a.length-1]);
System.out.println("Array value using for loop");
for(int i=0;i <a.length;i++)
{
	System.out.println(a[i]);
}
System.out.println("Array value using for each");
for(int x : a)
{
	System.out.println(x);
}
}
	}


