/*
 * Copyright 2013 CISIAD, UNED, Spain Licensed under the European Union Public
 * Licence, version 1.1 (EUPL) Unless required by applicable law, this code is
 * distributed on an "AS IS" basis, WITHOUT WARRANTIES OF ANY KIND.
 */

package org.openmarkov.inference.arcReversal;

/** @author artasom */
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
//import java.io.InputStream;
//import java.util.ArrayList;
//import java.util.HashMap;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openmarkov.core.exception.ConstraintViolationException;
import org.openmarkov.core.exception.IncompatibleEvidenceException;
import org.openmarkov.core.exception.NonProjectablePotentialException;
import org.openmarkov.core.exception.NotEvaluableNetworkException;
import org.openmarkov.core.exception.ParserException;
import org.openmarkov.core.exception.ProbNodeNotFoundException;
import org.openmarkov.core.exception.UnexpectedInferenceException;
import org.openmarkov.core.exception.WrongCriterionException;
import org.openmarkov.core.inference.InferenceAlgorithm;
import org.openmarkov.core.inference.InferenceAlgorithmTests;
import org.openmarkov.core.model.network.EvidenceCase;
import org.openmarkov.core.model.network.NetsFactory;
import org.openmarkov.core.model.network.ProbNet;
//import org.openmarkov.core.model.network.Variable;
//import org.openmarkov.core.model.network.potential.Potential;
//import org.openmarkov.core.model.network.potential.PotentialRole;
//import org.openmarkov.core.model.network.potential.TablePotential;
//import org.openmarkov.core.model.network.potential.UniformPotential;
import org.openmarkov.core.model.network.Variable;
import org.openmarkov.core.model.network.potential.Potential;
import org.openmarkov.core.model.network.potential.TablePotential;

public class ArcReversalTests extends InferenceAlgorithmTests {

	// Initialization
	@Before
	public void setUp() throws Exception {

		super.setUp();
		maxError = 1E-6;
	}

	
	@Override
	public InferenceAlgorithm buildInferenceAlgorithm(ProbNet probNet) throws NotEvaluableNetworkException {
		return new ArcReversal(probNet);
	}
	
/*	*//**
	 * Test for diagnosis problem
	 * @throws ParserException
	 * @throws IOException
	 * @throws FileNotFoundException
	 * @throws NotEnoughMemoryException
	 * @throws ProbNodeNotFoundException
	 * @throws ConstraintViolationException
	 * @throws NotEvaluableNetworkException
 * @throws UnexpectedInferenceException 
 * @throws IncompatibleEvidenceException 
	 *//*
	@Test
	public void testImposePoliciesIDDiagnosisProblem()
			throws FileNotFoundException,
			IOException, ParserException, ProbNodeNotFoundException,
			ConstraintViolationException, NotEvaluableNetworkException {
		ProbNet network;
		
		network = NetsFactory.createInfluenceDiagramDiagnosisProblem();
		addUniformPolicy(network,"D");	
		InferenceAlgorithm algorithm = buildInferenceAlgorithm(network);
		
		try {
			// test max expected utility
			Double meuEvaluation = algorithm.getGlobalUtility().values[0];
			assertEquals(90.2, meuEvaluation, maxError);
		} catch (Exception e) {
			printExceptionAndFailIfImplemented(e);
		}
	}
		
	
	private void addUniformPolicy(ProbNet network, String nameDecision) throws ProbNodeNotFoundException {
		ArrayList<Variable> variables;
		Potential potentialD;
		
		Variable variableD = network.getVariable(nameDecision);
		variables = new ArrayList<>();
		variables.add(variableD);
		potentialD = new UniformPotential(variables,PotentialRole.POLICY);
		network.addPotential(potentialD);
	}*/
	
	@Test
	public void testInferenceDecideTest() 
			throws NotEvaluableNetworkException, 
			IncompatibleEvidenceException, 
			UnexpectedInferenceException {
		double prevalence=0.07;
		double sensitivity=0.91;
		double specificity=0.97;
		ProbNet network;
		network = NetsFactory.createInfluenceDiagramDecisionTestProblemWithoutSV(prevalence, sensitivity, specificity);
		InferenceAlgorithm algorithm = buildInferenceAlgorithm(network);

		// Create an evidence case
		// (An evidence case is composed of a set of findings)
		EvidenceCase evidence = new EvidenceCase();

		// The first finding we introduce is the presence
		// of the symptom 
		//evidence.addFinding(probNet, "Dec:Test", "yes"); // 96.006 {Dec:Test=Dec:Test=yes, Therapy=Therapy=no}
		//evidence.addFinding(probNet, "Dec:Test", "no"); // 95.1 {Therapy=Therapy=no, Dec:Test=Dec:Test=no}
		//evidence.addFinding(probNet, "Therapy", "yes"); // 89.3 {Therapy=Therapy=yes, Dec:Test=Dec:Test=no}
		//evidence.addFinding(probNet, "Therapy", "no"); // 95.1 {Dec:Test=Dec:Test=no, Therapy=Therapy=no}
		//evidence.addFinding(probNet, "Disease", "present"); // 80 {Therapy=Therapy=yes, Dec:Test=Dec:Test=no}
		//evidence.addFinding(probNet, "Disease", "absent"); // 100 {Therapy=Therapy=no, Dec:Test=Dec:Test=no}

		//evidence.addFinding(probNet, "Test", "positive"); // Th: yes, Dec: yes, Util: 81.0459 || 96.6 {Therapy=Therapy=no, Dec:Test=Dec:Test=no}
		//evidence.addFinding(probNet, "Test", "negative"); // Th: no, Dec: yes, Util: 97.5145 || 96.6 {Therapy=Therapy=no, Dec:Test=Dec:Test=no}
		//evidence.addFinding(probNet, "Test", "not done"); // Th: no, Dec: no, Util: 95.1 || 98.6 {Therapy=Therapy=no, Dec:Test=Dec:Test=no}
		
		// no evidence: Utility = 96.006 {Therapy=Therapy=no, Dec:Test=Dec:Test=yes}
		
		// Create an instance of the inference algorithm
		// In this example, we use the variable elimination algorithm
		//InferenceAlgorithm inferenceAlgorithm = new ArcReversal(network);
		algorithm.setPreResolutionEvidence (evidence);
        //HashMap<Variable, TablePotential> individualProbabilities = null;
        //individualProbabilities = inferenceAlgorithm.getProbsAndUtilities();
		//algorithm.getProbsAndUtilities();
		
		
		
        System.out.println(((ArcReversal) algorithm).getGlobalUtility().values[0]);
        System.out.println(((ArcReversal) algorithm).getStrategy());
		try {
			// test max expected utility
			Double meuEvaluation = algorithm.getGlobalUtility().values[0];
			assertEquals(96.006, meuEvaluation, maxError);
		} catch (Exception e) {
			printExceptionAndFailIfImplemented(e);
		}
		
		// ||
		// ||
		// ||
		// vv
		
		// No tested !!!

		// ||
		// ||
		// ||
		// vv

/*		// Test optimal policy
		Variable D = null;
		try {
			D = network.getVariable("D");
		} catch (ProbNodeNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Potential policy = algorithm.getOptimizedPolicy(D);
		assertNotNull(policy);

		// Test the size of the domain of the policy
		List<Variable> domainPolicy = policy.getVariables();
		domainPolicy.remove(D);
		assertEquals(1, domainPolicy.size());
		
		// Test the optimal choice of the policy
		double[] truePolicy = { 1.0, 0.0, 0.0, 1.0 };
		assertTrue(areEquals(getTablePotential(policy).getValues(), truePolicy));*/
		
		
	}
	
	private TablePotential getTablePotential(Potential potential){
		TablePotential table=null;
		 try {
			 table = potential.tableProject(null, null).get(0);
		} catch (NonProjectablePotentialException
				| WrongCriterionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 return table;
	}
	
}
