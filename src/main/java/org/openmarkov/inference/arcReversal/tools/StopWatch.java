/*
 * Copyright 2013 CISIAD, UNED, Spain Licensed under the European Union Public
 * Licence, version 1.1 (EUPL) Unless required by applicable law, this code is
 * distributed on an "AS IS" basis, WITHOUT WARRANTIES OF ANY KIND.
 */

/*
http://docs.guava-libraries.googlecode.com/git-history/release/javadoc/com/google/common/base/Stopwatch.html
*/

package org.openmarkov.inference.arcReversal.tools;

//import java.lang.management.ManagementFactory;


public class StopWatch {

	private long startTime = 0;
	private long stopTime = 0;
	//private long elapsedTime = 0;
	private boolean running = false;
	
	private long getTime() {
		//return System.currentTimeMillis();
		//return ManagementFactory.getThreadMXBean().getCurrentThreadCpuTime();
		return System.nanoTime();
	}

	public void start() {
		// to come back after a resume...
		if (startTime == 0) {
			this.startTime = getTime();
		}
		this.running = true;
	}


	public void stop() {
		this.stopTime = getTime();
		this.running = false;
	}


	//elaspsed time in milliseconds
	public long getElapsedTime() {
		long elapsed;
		if (this.running) {
			elapsed = (getTime() - this.startTime);
		}
		else {
			elapsed = (this.stopTime - this.startTime);
		}
		return elapsed;
	}

	//elaspsed time in seconds
	public long getElapsedTimeSecs() {
		long elapsed;
		if (this.running) {
			elapsed = ((getTime() - this.startTime) / 1000);
		}
		else {
			elapsed = ((this.stopTime - this.startTime) / 1000);
		}
		return elapsed;
	}

}
