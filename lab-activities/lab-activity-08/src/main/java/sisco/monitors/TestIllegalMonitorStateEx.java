package sisco.monitors;

public class TestIllegalMonitorStateEx {

	public static void main(String[] args)  {

		Object lock = new Object();
        
		try {
			// synchronized (lock){
		        lock.wait();
				// can't call wait() without calling the lock
				// with syncronized we can call wait()
			// }
		} catch (Exception ex){
			ex.printStackTrace();
		}
	}

}
