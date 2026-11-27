package sisco.lost_updates;

import java.util.concurrent.locks.*;

public class SafeCounter extends UnsafeCounter{

    private Lock lock;
	
	public SafeCounter(int base, Lock lock){
        super(base);
        this.lock = lock;
	}
	
	public void inc(){
        try {
            lock.lockInterruptibly();
            super.inc();	
        } catch (InterruptedException ex) {
        } finally {
            lock.unlock();
        }
	}
}
