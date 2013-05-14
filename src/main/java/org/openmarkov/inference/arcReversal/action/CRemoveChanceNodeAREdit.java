package org.openmarkov.inference.arcReversal.action;

import java.util.List;
import org.openmarkov.core.model.network.ProbNet;
import org.openmarkov.core.model.network.Variable;
import org.openmarkov.core.model.network.potential.TablePotential;
import org.openmarkov.core.model.network.potential.operation.DiscretePotentialOperations;
import org.openmarkov.inference.arcReversal.ArcReversal;
//import org.openmarkov.inference.arcReversal.ArcReversal.InferencePurpose;
//import org.openmarkov.inference.arcReversal.ArcReversal.InferenceState;

@SuppressWarnings("serial")
/** Removes a chance node in an Arc Reversal algorithm.
 * This Edit class is valid for Bayesian networks and influence diagrams.
 * */
public class CRemoveChanceNodeAREdit extends CRemoveNodeAREdit {
	
	//InferencePurpose purpose,
	//,
	//InferenceState inferenceState
	public CRemoveChanceNodeAREdit(ProbNet probNet,
			List<TablePotential> constantPotentials,	 
			Variable variableToDelete, 
			ArcReversal arcReversal,
			boolean isLastVariable) {
		super(probNet,constantPotentials,variableToDelete,arcReversal,CRemoveChanceNodeAREdit.class,isLastVariable); // purpose, ,inferenceState
	
	}

	//InferencePurpose purpose, 
	//,
	//InferenceState inferenceState
	public CRemoveChanceNodeAREdit(ProbNet probNet,
			List<TablePotential> constantPotentials,	
			Variable variableToDelete, 
			ArcReversal arcReversal) {
		this(probNet,constantPotentials,variableToDelete,arcReversal,false); // purpose, ,inferenceState
	
	}


	/** @return <code>String</code> */
	public String toString() {
		return new String("CRemoveChanceNodeAREdit: " +	variable);
	}


	/*@Override
	protected TablePotential auxMarginalizePotentials(ArrayList<Potential> arrayListPotentials)
			throws NotEnoughMemoryException {
		ArrayList<Variable> variablesToKeep = new ArrayList<Variable>();
		for (Potential auxPot:arrayListPotentials){
			ArrayList<Variable> auxArrayVariables = auxPot.getVariables();
			for (Variable auxVar:auxArrayVariables){
				if (!variablesToKeep.contains(auxVar)){
					variablesToKeep.add(auxVar);
				}
			}
		}
		
		variablesToKeep.remove(variable);
		ArrayList<Variable> variablesToEliminate =new ArrayList<Variable>();
		variablesToEliminate.add(variable);
				

				TablePotential marginalizedPotential = 
					(TablePotential) DiscretePotentialOperations
					.multiplyAndMarginalize(
							arrayListPotentials, variablesToKeep, variablesToEliminate);
				
				return marginalizedPotential;
	}*/

	@Override
	protected TablePotential auxMarginalizePotentials(List<TablePotential> arrayListPotentials)
	 {

				TablePotential marginalizedPotential = 
					(TablePotential) DiscretePotentialOperations
					.multiplyAndMarginalize(
							arrayListPotentials, variable);
				
				return marginalizedPotential;
	}


	

}
