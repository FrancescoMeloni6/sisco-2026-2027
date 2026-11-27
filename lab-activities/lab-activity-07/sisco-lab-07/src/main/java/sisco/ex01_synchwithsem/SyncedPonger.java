package sisco.ex01_synchwithsem;

import java.util.concurrent.Semaphore;

public class SyncedPonger extends ActiveComponent {

	private Semaphore mutexPing;
	private Semaphore mutexPong;
	
	public SyncedPonger(Semaphore mutexPing, Semaphore mutexPong) {
		this.mutexPing = mutexPing;
		this.mutexPong = mutexPong;
	}	
	
	public void run() {
		while (true) {
			try {
				mutexPong.acquire();
				println("pong");
                sleep(500);
			} catch (Exception ex) {}
			finally {
				mutexPing.release();
			}
		}
	}
}