/*
 * Copyright 2013 CISIAD, UNED, Spain Licensed under the European Union Public
 * Licence, version 1.1 (EUPL) Unless required by applicable law, this code is
 * distributed on an "AS IS" basis, WITHOUT WARRANTIES OF ANY KIND.
 */

package org.openmarkov.inference.arcReversal.tools;

import org.openmarkov.core.exception.NonProjectablePotentialException;
import org.openmarkov.core.exception.WrongCriterionException;
import org.openmarkov.core.model.network.ProbNet;
import org.openmarkov.core.model.network.ProbNode;
import org.openmarkov.core.model.network.potential.Potential;

/**
 * 
 * @author artasom
 *
 */
public class ProbNetSize {

	//private long maxProbNetSize = 0;
	private long maxProbNetSizeCPT = 0;
	private long maxProbNetSizeVar = 0;


	public long getMaxProbNetSizeCPT() {
		return this.maxProbNetSizeCPT;
	}

	public long getMaxProbNetSizeVar() {
		return this.maxProbNetSizeVar;
	}


	/*
	public void setMaxProbNetSize(long maxProbNetSize) {
		this.maxProbNetSize = maxProbNetSize;
	}
	 */

	public void updateMaxProbNetSize(ProbNet probNet) {

		long sizeCPT = 0;
		long sizeVariables = 0;

		for (ProbNode probNode : probNet.getProbNodes()) {
			for (Potential potential : probNode.getPotentials()) {
				try {
					sizeCPT += potential.getCPT().getTableSize() * (8);
					sizeVariables += potential.getVariables().size() * (8);
				} catch (NonProjectablePotentialException
						| WrongCriterionException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}	
		if (sizeCPT > this.maxProbNetSizeCPT) {
			this.maxProbNetSizeCPT = sizeCPT;
		}
		if (sizeVariables > this.maxProbNetSizeVar) {
			this.maxProbNetSizeVar = sizeVariables;
		}
	}

}
