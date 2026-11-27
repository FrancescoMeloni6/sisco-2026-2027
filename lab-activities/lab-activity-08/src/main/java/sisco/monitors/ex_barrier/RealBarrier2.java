package sisco.monitors.ex_barrier;

public class RealBarrier2 implements Barrier {

    private int maxParticipants;
    private int currParticipants;
	
	public RealBarrier2(int nParticipants) {
        this.maxParticipants = nParticipants;
        this.currParticipants = 0;
    }
	
	@Override
	public synchronized void hitAndWaitAll() throws InterruptedException {
        try {
            currParticipants++;
			while (!isFull()) {
				wait();
			}
		} finally {
			notifyAll();
		}
	}

    private boolean isFull() {
        return maxParticipants == currParticipants;
    }
	
}
