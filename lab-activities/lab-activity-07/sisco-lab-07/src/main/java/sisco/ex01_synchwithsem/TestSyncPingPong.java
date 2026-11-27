package sisco.ex01_synchwithsem;

import java.util.concurrent.Semaphore;

public class TestSyncPingPong {
	public static void main(String[] args) throws InterruptedException {

        Semaphore mutexPing = new Semaphore(1);
        Semaphore mutexPong = new Semaphore(1);

		mutexPong.acquire();
		
		new SyncedPinger(mutexPing, mutexPong).start();
		new SyncedPonger(mutexPing, mutexPong).start();
		
	}

}
