package multithreadingConcept;

public class Counter {

	 private int count=0;

	public void  getCount() {
		System.out.println(count);
	}
  //snchronized whole method 
//	public synchronized void increament() {
//		count++;
//	}
	
	
	//we can also give synchronised as a
	public synchronized void increament() {
		synchronized(this)
		{
			count++;
		}

	}
}
