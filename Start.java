public class Start{
	public static void main(String[]args){
		
		System.out.println("total unique books:"+Book.uniqueBookCounter);
		Book b1=new Book();
		b1.setBookName("Physics 1st paper");
		b1.setBookAuthor("Dr.Amir Hossain");
		b1.setBookId("2025");
		b1.setBookType("Science");
		b1.setBookCopy(2);
		b1.showDetails();
		//System.out.println("total unique books:"+ Book.uniqueBookCounter);
		Book b2= new Book("ICT","Mahabubur Rahman","2024","Techonoloyg",9);
		b2.showDetails();
		
		//Book.uniqueBookCounter=;
		//System.out.println("total unique books:"+ Book.uniqueBookCounter);
		Book b3= new Book("JAVA","Herbert Schildt","3489","Programming Language",0);
		b3.addBookCopy(90);
		//System.out.println("total unique books:"+ Book.uniqueBookCounter);
		b3.showDetails();
		
		Book b4= new Book("C++","Bjarne Stroustrup","12589","Programming Language",150);
		b4.addBookCopy(30);
		b4.showDetails();
		System.out.println("total unique books:"+ Book.uniqueBookCounter);
		
	
	
	
	
	}
}