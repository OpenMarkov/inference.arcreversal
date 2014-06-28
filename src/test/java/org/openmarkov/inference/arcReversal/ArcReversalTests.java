/*
 * Copyright 2013 CISIAD, UNED, Spain Licensed under the European Union Public
 * Licence, version 1.1 (EUPL) Unless required by applicable law, this code is
 * distributed on an "AS IS" basis, WITHOUT WARRANTIES OF ANY KIND.
 */

package org.openmarkov.inference.arcReversal;

/** @author artasom */

import org.junit.Before;
import org.junit.Test;
import org.openmarkov.core.exception.*;
import org.openmarkov.core.inference.InferenceAlgorithm;
import org.openmarkov.core.model.network.ProbNet;
import org.openmarkov.core.model.network.potential.Potential;
import org.openmarkov.core.model.network.potential.TablePotential;
import org.openmarkov.io.probmodel.PGMXReader;
import sun.reflect.generics.reflectiveObjects.NotImplementedException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import static org.junit.Assume.assumeTrue;

public class ArcReversalTests  { //extends InferenceAlgorithmTests {

    protected double maxError = 1E-14;

    private final String fileExtension = ".pgmx";

    private String bayesNetworkName;
    private InputStream file;
    private PGMXReader pgmxReader;
    private ProbNet probNet;
    private HashMap<String,Double> basicPomdpExpectedUtilities = new HashMap<>();
    private HashMap<String,Double> basicDecisionProblemExpectedUtilities = new HashMap<>();

    // Initialization
    @Before
    public void setUp() throws Exception {
        // POMDP probabilistic networks expected utilities
        basicPomdpExpectedUtilities.put("ACIDs-BPOMDP-1.pgmx",1.2577423025406183);
        basicPomdpExpectedUtilities.put("ACIDs-BPOMDP-2.pgmx",1.4084729786407297);
        basicPomdpExpectedUtilities.put("ACIDs-BPOMDP-3.pgmx",2.27407382511335);
        basicPomdpExpectedUtilities.put("ACIDs-BPOMDP-4.pgmx",1.924079614009766);
        basicPomdpExpectedUtilities.put("ACIDs-BPOMDP-5.pgmx",0.00);
        basicPomdpExpectedUtilities.put("ACIDs-BPOMDP-6.pgmx",0.00);
        basicPomdpExpectedUtilities.put("ACIDs-BPOMDP-7.pgmx",0.00);
        basicPomdpExpectedUtilities.put("ACIDs-BPOMDP-8.pgmx",0.00);
        basicPomdpExpectedUtilities.put("ACIDs-BPOMDP-9.pgmx",0.00);
        basicPomdpExpectedUtilities.put("ACIDs-BPOMDP-10.pgmx",0.00);
        // Decision problem probabilistic networks expected utilities
        basicDecisionProblemExpectedUtilities.put("ACIDs-DP-1.pgmx",0.7678498705000001);
        basicDecisionProblemExpectedUtilities.put("ACIDs-DP-2.pgmx",0.4662215607046728);
        basicDecisionProblemExpectedUtilities.put("ACIDs-DP-3.pgmx",0.6661076048299583);
        basicDecisionProblemExpectedUtilities.put("ACIDs-DP-4.pgmx",0.45048860400000007);
        basicDecisionProblemExpectedUtilities.put("ACIDs-DP-5.pgmx",0.18089334720000005);
        basicDecisionProblemExpectedUtilities.put("ACIDs-DP-6.pgmx",0.8962717960000004);
        basicDecisionProblemExpectedUtilities.put("ACIDs-DP-7.pgmx",0.7209109666026048);
        basicDecisionProblemExpectedUtilities.put("ACIDs-DP-8.pgmx",0.00);
        basicDecisionProblemExpectedUtilities.put("ACIDs-DP-9.pgmx",0.00);
        basicDecisionProblemExpectedUtilities.put("ACIDs-DP-10.pgmx",0.00);
    }


    //@Override
    public InferenceAlgorithm buildInferenceAlgorithm(ProbNet probNet) throws NotEvaluableNetworkException {
        return new ArcReversal(probNet);
    }
	
/*	*//**
     * Test for diagnosis problem
     * @throws ParserException
     * @throws IOException
     * @throws FileNotFoundException
     * @throws NodeNotFoundException
     * @throws ConstraintViolationException
     * @throws NotEvaluableNetworkException
     * @throws UnexpectedInferenceException
     * @throws IncompatibleEvidenceException
     *//*
	@Test
	public void testImposePoliciesIDDiagnosisProblem()
			throws FileNotFoundException,
			IOException, ParserException, NodeNotFoundException,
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
		
	
	private void addUniformPolicy(ProbNet network, String nameDecision) throws NodeNotFoundException {
		ArrayList<Variable> variables;
		Potential potentialD;
		
		Variable variableD = network.getVariable(nameDecision);
		variables = new ArrayList<>();
		variables.add(variableD);
		potentialD = new UniformPotential(variables,PotentialRole.POLICY);
		network.addPotential(potentialD);
	}*/

    @Test
    public void testBasicPOMDPsIDs() {

        InferenceAlgorithm inferenceAlgorithmAR;
        Double inferenceMeu;
        String netFolder = "BPOMDP/";
        int bottomLimit = 1;
        int upperLimit = 5;

        for (int i = bottomLimit; i < upperLimit; i++) {
            try {

                bayesNetworkName = "ACIDs-BPOMDP-" + i + fileExtension;

                System.out.println("Network in analysis: " + bayesNetworkName);

                // Open the file containing the network
                file = getClass().getClassLoader().getResourceAsStream(netFolder + bayesNetworkName);

                // Load the Bayesian network
                pgmxReader = new PGMXReader();
                probNet = pgmxReader.loadProbNet(file, netFolder + bayesNetworkName).getProbNet();

                inferenceAlgorithmAR = new ArcReversal(probNet);
                inferenceMeu = inferenceAlgorithmAR.getGlobalUtility().values[0];

                assertEquals(basicPomdpExpectedUtilities.get(bayesNetworkName), inferenceMeu, maxError);

            } catch (Exception e) {
                printExceptionAndFailIfImplemented(e);
            }
        }
    }

    @Test
    public  void  testDecisionProblemIDs() {
        InferenceAlgorithm inferenceAlgorithmAR;
        Double inferenceMeu;
        String netFolder = "DP/";
        int bottomLimit = 1;
        int upperLimit = 8;

        for (int i = bottomLimit; i < upperLimit; i++) {
            try {

                bayesNetworkName = "ACIDs-DP-" + i + fileExtension;

                System.out.println("Network in analysis: " + bayesNetworkName);

                // Open the file containing the network
                file = getClass().getClassLoader().getResourceAsStream(netFolder + bayesNetworkName);

                // Load the Bayesian network
                pgmxReader = new PGMXReader();
                probNet = pgmxReader.loadProbNet(file, netFolder + bayesNetworkName).getProbNet();

                inferenceAlgorithmAR = new ArcReversal(probNet);
                inferenceMeu = inferenceAlgorithmAR.getGlobalUtility().values[0];

                assertEquals(basicDecisionProblemExpectedUtilities.get(bayesNetworkName), inferenceMeu, maxError);

            } catch (Exception e) {
                printExceptionAndFailIfImplemented(e);
            }
        }
    }

    //@Test
    public void testInferenceDecideTest()
            throws NotEvaluableNetworkException,
            IncompatibleEvidenceException,
            UnexpectedInferenceException {
        double prevalence=0.07;
        double sensitivity=0.91;
        double specificity=0.97;
/*        ProbNet network;
        network = NetsFactory. createInfluenceDiagramDecisionTestProblemWithoutSV(prevalence, sensitivity, specificity);
        InferenceAlgorithm algorithm = buildInferenceAlgorithm(network);

        // Create an evidence case
        // (An evidence case is composed of a set of findings)
        EvidenceCase evidence = new EvidenceCase();*/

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
        ////algorithm.setPreResolutionEvidence (evidence);
        //HashMap<Variable, TablePotential> individualProbabilities = null;
        //individualProbabilities = inferenceAlgorithm.getProbsAndUtilities();
        //algorithm.getProbsAndUtilities();



        ////System.out.println((algorithm).getGlobalUtility().values[0]);
        ////System.out.println(((ArcReversal) algorithm).getStrategy());
        try {
            // test max expected utility
            ////Double meuEvaluation = algorithm.getGlobalUtility().values[0];
            ////assertEquals(96.006, meuEvaluation, maxError);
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
		} catch (NodeNotFoundException e) {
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

    /**
     * @param network
     * @return An InferenceAlgorithm for 'network'. If the network is not evaluable
     * with the algorithm then the test calling this method is skipped.
     */
    private InferenceAlgorithm buildInferenceAlgorithmAndSkipTestIfNotEvaluable(
            ProbNet network) {
        boolean isEvaluable;
        InferenceAlgorithm algorithm = null;

        //If the network is not evaluable then the test is skipped
        isEvaluable = true;
        try {
            algorithm = buildInferenceAlgorithm(network);
        } catch (NotEvaluableNetworkException e1) {
            isEvaluable = false;
        }
        assumeTrue(isEvaluable);
        return algorithm;
    }
    /**
     * @param e
     */
    @SuppressWarnings("restriction")
    protected void printExceptionAndFailIfImplemented(Exception e) {
        if (e.getClass()!=NotImplementedException.class){
            e.printStackTrace();
            fail();
        }
    }

}
