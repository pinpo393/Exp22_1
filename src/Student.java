
public class Student {
	
	String name;
	int grade;
	
	Student(String n, int g){
		
		name = n;
		grade = g;
	}
	
		void showInfo() {
		System.out.println( name  + "さんは" +  grade+ "年生です");
	}
	
}
