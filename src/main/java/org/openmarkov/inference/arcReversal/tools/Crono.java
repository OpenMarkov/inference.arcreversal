/*
 * Copyright 2013 CISIAD, UNED, Spain Licensed under the European Union Public
 * Licence, version 1.1 (EUPL) Unless required by applicable law, this code is
 * distributed on an "AS IS" basis, WITHOUT WARRANTIES OF ANY KIND.
 */

package org.openmarkov.inference.arcReversal.tools;


import java.math.BigInteger;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author artasom
 */
public class Crono extends Thread {
	private boolean running = false;
	private BigInteger elapsedTime = BigInteger.ZERO;
	
	@Override
	public void run() {
		while(running) {
			try {
				sleep(1);
			elapsedTime = elapsedTime.add(BigInteger.ONE);
			} catch (InterruptedException ex) {
				Logger.getLogger(Crono.class.getName()).log(Level.SEVERE, null, ex);
			}
		}
	}

	public void stopCrono(Thread crono) {
		running = false;
		float difference = elapsedTime.longValue();
		System.out.println(difference + " ms" + " == " + difference/1000 + " s" + " == " + (int)(difference/1000)/3600 + " h");
	}

	public void sleepCrono() {
		running = false;
	}

	@Override
	public void start() {
		running = true;
	}
	
	public long getElapsedTime (Thread crono) {
		return elapsedTime.longValue();
	}
	
}


