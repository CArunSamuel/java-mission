class Student{
	
	private String name;
	private double[] marks ;
	

	Student(String name, double[] marks){
		this.name = name;
		this.marks = marks;
	}
	String getName(){
		return name;
	}
	
	double calculateTotal(){
		
		double total = 0;
		
		for(int i = 0; i < marks.length; i++){
			total += marks[i];
		}
		return total;		
	}
	
	double calculateAvg(){
		
		double total=calculateTotal();
		double average = (total) / marks.length;
		return average;		
	}
	
	String calculateGrade(){
		
		double average	= calculateAvg();
		
		if (average > 90) {
			return " A* " ;
		}
		else if (	average >= 80 && average <= 90){
			return " A ";
		}	
		else if (	average >= 70 && average <= 80){
			return " B ";
		}	
		else if (	average >= 60 && average <= 70){
			return " C ";
		}	
		else if (	average >= 50 && average <= 60){
			return " D ";
		}			
		return " F ";
	}
	
	void printDetails(){
		System.out.println(" StudentName " + getName());
		System.out.println(" Total " + calculateTotal());
		System.out.println(" Average " + calculateAvg());
		System.out.println(" Grade " + calculateGrade());
	}
}

class Course{
	
	String name;
	Student[] students;


	Course(String name, Student[] students){
		this.name = name;
		this.students = students;
	}
	
	double  calculateAvg(){
	
		double sumOfAverage = 0;	
		for(int i = 0 ; i < students.length; i++){
					
			sumOfAverage +=  students[i].calculateAvg();						
     		//System.out.println( students[i].calculateAvg());	
			//System.out.println(students[i].getName());			
		}
		double courseAverage = sumOfAverage / students.length;
		return courseAverage;		
	}

}



public class StudentTest{
	public static void main(String[] args){
		
		double[] marks1 = {91, 90, 92.5};
		Student student1 = new Student("Sam", marks1);
		student1.printDetails();
		
		double[] marks2 = {82, 80, 85.5};
		Student student2 = new Student("kumar", marks2);
		double total2=student2.calculateTotal();
		System.out.println(total2);		
		double averageStudent2 =student2.calculateAvg();
		System.out.println(averageStudent2);
		String grade2= student2.calculateGrade();
		System.out.println(grade2);
		
		double[] marks3 = {70, 80, 72.5};
		Student student3 = new Student("Elza", marks3);
		student3.printDetails();
		
		double[] marks4 = {70, 60, 62.5};
		Student student4 = new Student("Indira", marks4);
		student4.printDetails();
		
		double[] marks6 = {40, 30, 22.5};
		Student student6 = new Student("Arun", marks6);
		student6.printDetails();
		
		Student[] students = {student1 ,student2, student3, student4, student6};
		Course course = new Course("Ak ", students);
		double courseAverage = course.calculateAvg();
		System.out.println(courseAverage);
		
		//String grade3= student3.calculateGrade();
		//System.out.println(grade3);
		
	}
}

//funtional programming - difference
//obj orientedprogramming

/* receive the total 
count the number of total;
received total by count;
Sout(avg);


🔥 8 Core Triggers — Idha mattum strong-aa remember pannu
Class → blueprint
Object → actual instance
Instance variable → object oda state/data
Method → object oda behavior/action
Parameter → method definition-la receive panra variable
Argument → method call-la pass panra value
Return → method-lendhu caller-kku value back
Java pass-by-value → value copy aagum
🧠 One-line master picture:

Object has data → method uses data → arguments can enter method → method can return a value → Java passes values by copying them.



student average > 90 = A*;

double average	= calculateAvg();
if (average > 90) {
	System.out.println(" A* ");
}
 (average > 90) {
	System.out.println(" A* ");
}
80 - 90 = A;
70 - 80 = B;
60 - 70 = c;
50 - 60 = d;
<50 = f;

sum of student averages / number of students;
already we have avg ();


*/