package sisco.check_act;

import java.util.concurrent.locks.*;

public class SafeWorkerB extends Thread{
	
	private BoundedCounter counter;
	private int ntimes;
	private Lock lock;
	
	public SafeWorkerB(BoundedCounter c, int ntimes, Lock lock){
		counter = c;
		this.ntimes = ntimes;
		this.lock = lock;
	}
	
	public void run(){
		try {
			for (int i = 0; i < ntimes; i++){
				lock.lock();
				if (counter.getValue() < 1){
					counter.inc();
				}
				lock.unlock();
			}
		} catch (Exception ex){
			ex.printStackTrace();
		}
	}
}
