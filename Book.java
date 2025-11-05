public class Book{
	private String bookName;
	private String bookAuthor;
	private String bookId;
	private String bookType;
	private int bookCopy;  
	
	public static int uniqueBookCounter=0;
	
	public  Book(){
		System.out.println("Empty parameterized");
			uniqueBookCounter++;
	}
	public Book(String bookName,String bookAuthor,String bookId,String bookType,int bookCopy){
		setBookName(bookName);
		setBookAuthor(bookAuthor);
		setBookId(bookId);
		setBookType(bookType);
		setBookCopy(bookCopy);
		uniqueBookCounter++;
	}
	public void setBookName(String bookName){
		this.bookName=bookName;
	}
	public String getBookName(){
		return bookName;
	}
	public void setBookAuthor(String bookAuthor){
		this.bookAuthor=bookAuthor;
	}
	public String getBookAuthor(){
		return bookAuthor;
	}
	public void setBookId(String bookId){
		this.bookId=bookId;
	}
	public String getBookId(){
		return bookId;
	}
	public void setBookType(String bookType){
		this.bookType=bookType;
	}
	public String getBookType(){
		return bookType;
	}
	public void setBookCopy(int bookCopy){
		this.bookCopy=bookCopy;
	}
		public int getBookCopy(){
		return bookCopy;
	}
	public void addBookCopy(int x){
		bookCopy=bookCopy+x;
	}
	public void showDetails(){
		System.out.println("Name of Book:"+bookName);
		System.out.println("Name of Author:"+bookAuthor);
		System.out.println("Id number of Book:"+bookId);
		System.out.println("Number  of copy  Book:"+bookCopy);
		System.out.println("Type of Book:"+bookType);
		System.out.println("--------------------");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}