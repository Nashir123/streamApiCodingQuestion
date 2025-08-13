package exceptionHandaling;

public class ExceptionHandaling {

	public static void main(String[] args) throws MyException {
		// TODO Auto-generated method stub

		  int s=0;
		   try {
			   for(int i=-5;i<=10;i++)
				  { 
				     if(i==0) {
				    	 throw new MyException("This is divide by zero exception !!");
				     }
					  s=s+20/i;
				  }
		   }
		   catch(MyException e)
		   {
			   System.out.println(e.getMessage());
		   }
			
		  
	
		 
		  System.out.println(s);
	}

}
