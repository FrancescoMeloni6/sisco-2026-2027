package sisco.monitors.ex_latch;

public class RealLatch implements Latch {

    private int nWaiting;
    private int maxWaiting;
	
	public RealLatch(int maxWaiting) {
        this.nWaiting = 0;
        this.maxWaiting =  maxWaiting;
    }
	
	@Override
	public synchronized void await() throws InterruptedException {
        while (!isFull()) {
            Thread.sleep(100);
        }
    }

	@Override
	public void countDown() {
        nWaiting++;
    }

	private boolean isFull() {
        return maxWaiting == nWaiting;
    }

}
