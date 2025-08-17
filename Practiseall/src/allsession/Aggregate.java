package allsession;

public class Aggregate {

	public static void main(String[] args) {
int English = 85;
int Maths = 90;
int Science = 80;
int History = 70;
int Geography = 95;
int Aggregate = English + Maths + Science  + History  + Geography;
float Perentage = (float)Aggregate/5;
System.out.println("AGGREGATE :" + Aggregate + "\nPERCENTAGE :" + Perentage);
	}

}
