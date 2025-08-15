package multithreadingConcept;

public class Multithreading {

	public static void main(String[] args) throws InterruptedException {
		//same object shared to t1 and t2
		Counter counter =new Counter();
		MyThread t1=new MyThread(counter);
		MyThread t2=new MyThread(counter);
       
		t1.start();
		t2.start();
		
		try {
			t1.join();
			t2.join();
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		counter.getCount();
//		Thread1 t1=new Thread1();
//		Thread2 t2=new Thread2();
//		Thread t=new Thread(t2);
		
		
//	
//				t1.start();
//				for(int i=0;i<100;i++)
//				{
//					System.out.println("Nashir");
//				}
//				//t1.sleep(1000);
//				t.start();
//				
			
	}

}
