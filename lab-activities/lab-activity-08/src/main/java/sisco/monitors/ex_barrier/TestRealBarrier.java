package sisco.monitors.ex_barrier;

import java.util.ArrayList;
import java.util.List;

public class TestRealBarrier {

	public static void main(String[] args) {
		
		int nWorkers = 10;
		
		/* this barrier is not working */
		Barrier barrier1 = new RealBarrier(nWorkers);
		Barrier barrier2 = new RealBarrier2(nWorkers);
		
		//test(barrier1, nWorkers);
		test(barrier2, nWorkers);
	}

    private static void test(Barrier barrier, int nWorkers) {		
		List<Worker> workers = new ArrayList<Worker>();
		for (int i = 0; i < nWorkers; i++) {
			workers.add(new Worker("Worker-"+i, barrier));
		}

		for (Worker w: workers) {
			w.start();
		}
    }
}
