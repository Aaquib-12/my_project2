package Methods;

public interface WebDriver {
public void get();
public void click();
public static void doubleclick()
{
System.out.println("Doubleclick");
}
public default void rightclick()
{
	System.out.println("Right click");
}


}
