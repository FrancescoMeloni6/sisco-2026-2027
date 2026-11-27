package sisco.ex01_synchwithsem;

import java.util.concurrent.Semaphore;

public class SyncedPinger extends ActiveComponent {

	private Semaphore mutexPing;
	private Semaphore mutexPong;
	
	public SyncedPinger(Semaphore mutexPing, Semaphore mutexPong) {
		this.mutexPing = mutexPing;
		this.mutexPong = mutexPong;
	}	
	
	public void run() {
		while (true) {
			try {
				mutexPing.acquire();
				println("ping");
				sleep(500);
			} catch (Exception ex) {}
			finally {
				mutexPong.release();
			}
		}
	}
}