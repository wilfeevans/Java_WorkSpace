package InterviewPractise;

public class VowelsConsonants {

	public static void main(String[] args) 
	{
	    int count=0;
		String str= "Sample Elephant";
		String st = str.replaceAll("[^A,E,I,O,U,a,e,i,o,u]","");
		 
		 System.out.println(st);
		
		 System.out.println("Vowels Count: " + st.length());
		
		 String con= str.replaceAll("[A,E,I,O,U,a,e,i,o,u\\s]","");
		 System.out.println(con);
		 System.out.println("Consanant Count:" +con.length());

	}

}
