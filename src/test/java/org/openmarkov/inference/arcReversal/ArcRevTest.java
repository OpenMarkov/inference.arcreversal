package org.openmarkov.inference.arcReversal;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openmarkov.core.exception.IncompatibleEvidenceException;
import org.openmarkov.core.exception.NotEvaluableNetworkException;
import org.openmarkov.core.exception.UnexpectedInferenceException;
import org.openmarkov.core.inference.InferenceAlgorithm;
import org.openmarkov.core.model.network.EvidenceCase;
import org.openmarkov.core.model.network.NetsFactory;
import org.openmarkov.core.model.network.ProbNet;

public class ArcRevTest {

	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
	}

	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	}

	// Initialization
	@Before
	public void setUp() throws Exception {
		//super.setUp();
		//maxError = 1E-6;
	}

	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void test() {
		fail("Not yet implemented");
	}
	
	public InferenceAlgorithm buildInferenceAlgorithm(ProbNet probNet) throws NotEvaluableNetworkException {
		return new ArcReversal(probNet);
	}
	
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
		algorithm.getProbsAndUtilities();
        System.out.println(((ArcReversal) algorithm).getGlobalUtility());
        System.out.println(((ArcReversal) algorithm).getStrategy());
		try {
			// test max expected utility
			Double meuEvaluation = algorithm.getGlobalUtility().values[0];
			assertEquals(90.2, meuEvaluation, 1E-6);
		} catch (Exception e) {
			fail("helo");
			//printExceptionAndFailIfImplemented(e);
		}
	}

}
