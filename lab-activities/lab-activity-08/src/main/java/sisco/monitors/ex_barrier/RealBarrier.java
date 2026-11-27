package sisco.monitors.ex_barrier;
import java.util.concurrent.locks.*;

public class RealBarrier implements Barrier {

    private int maxParticipants;
    private int currParticipants;
    private Lock lock;
    private Condition notFull;
	
	public RealBarrier(int nParticipants) {
        this.maxParticipants = nParticipants;
        this.lock = new ReentrantLock();
        this.currParticipants = 0;
		notFull = lock.newCondition();
    }
	
	@Override
	public void hitAndWaitAll() throws InterruptedException {
        try {
			lock.lock();
            currParticipants++;
			while (!isFull()) {
				notFull.await();
			}
			notFull.signal();
		} finally {
			lock.unlock();
		}
	}

    private boolean isFull() {
        return maxParticipants == currParticipants;
    }
	
}
