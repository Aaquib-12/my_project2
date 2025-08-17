package Arrays;

import java.util.Scanner;

public class Stringreverse {

	public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter String");
String name = scan.nextLine();
System.out.println("Name before reverse :" + name);
char a[] = name.toCharArray();
int j = a.length-1;
for(int i =0;i<a.length/2;i++,j--)
{
	char temp = a[i];
	a[i]=a[j];
	a[j]= temp;
}
name = new String(a);
System.out.println("Name after reverse :" + name);
	}

}
