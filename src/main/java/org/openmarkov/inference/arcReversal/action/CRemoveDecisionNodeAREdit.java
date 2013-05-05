package org.openmarkov.inference.arcReversal.action;

import java.util.List;

import org.openmarkov.core.model.network.ProbNet;
import org.openmarkov.core.model.network.Variable;
import org.openmarkov.core.model.network.potential.TablePotential;
import org.openmarkov.core.model.network.potential.operation.DiscretePotentialOperations;
import org.openmarkov.inference.arcReversal.ArcReversal;
import org.openmarkov.inference.arcReversal.ArcReversal.InferencePurpose;
import org.openmarkov.inference.arcReversal.ArcReversal.InferenceState;


@SuppressWarnings("serial")
/** Removes a decision node in a variable elimination algorithm.
 * This Edit class is valid for Bayesian networks and influence diagrams.
 * */
public class CRemoveDecisionNodeAREdit extends CRemoveNodeAREdit {

	public CRemoveDecisionNodeAREdit(ProbNet probNet,
	                                 List<TablePotential> constantPotentials,
			InferencePurpose purpose, Variable variableToDelete,
			ArcReversal arcReversal, boolean isLastVariable,
			InferenceState inferenceState) {
		super(probNet, constantPotentials, purpose, variableToDelete,
				arcReversal, CRemoveDecisionNodeAREdit.class,
				isLastVariable, inferenceState);

	}

	
	public CRemoveDecisionNodeAREdit(ProbNet probNet,List<TablePotential> constantPotentials,InferencePurpose purpose, 
			Variable variableToDelete, ArcReversal arcReversal,InferenceState inferenceState) {
		this(probNet,constantPotentials,purpose,variableToDelete,arcReversal,false,inferenceState);
	
	}


	@Override
	protected TablePotential auxMarginalizePotentials(List<TablePotential> potentials) {	
		
		TablePotential[] newPotentials = DiscretePotentialOperations
			    .multiplyAndMaximizeUniformly(potentials, variable);
			TablePotential newPotential = 
				newPotentials[0];
		if (DiscretePotentialOperations.isThereAUtilityPotential(potentials)){
			//Save the policy
			policy = newPotentials[1];
		}
		return newPotential;
	
	}
	
	/*private boolean isThereAUtilityPotential(
			ArrayList<Potential> arrayListPotentials) {
		boolean isThere = false;
		for (int i=0;(i<arrayListPotentials.size())&&!isThere;i++){
			isThere = arrayListPotentials.get(i).getPotentialRole()==PotentialRole.UTILITY;
		}
		return isThere;
	}
*/


}
