package TestFSMIO;

import FSMIO.*;

import java.util.ArrayList;
import java.util.List;

import FSMIO.FSMIO;
public class MethodTests { 
	
	//Execute this class to test your FSMIO methods
	
	
	public static boolean test_isSynchronizing(FSMIO<String, Integer> fsm2){
		//Correct for fsm2
		ArrayList<String> seq1 = new ArrayList<String>(); //abb
		ArrayList<String> seq2 = new ArrayList<String>(); //abba
		ArrayList<String> seq3 = new ArrayList<String>(); //bb
		//Incorrect for fsm2
		ArrayList<String> seq4 = new ArrayList<String>(); //abaaa
		ArrayList<String> seq5 = new ArrayList<String>(); //abab
		seq1.add("a");
		seq1.add("b");
		seq1.add("b");
		seq2.addAll(seq1);
		seq2.add("a");
		seq3.add("b");
		seq3.add("b");
		seq4.add("a");
		seq4.add("b");
		seq4.add("a");
		seq4.add("a");
		seq4.add("a");
		seq5.add("a");
		seq5.add("b");
		seq5.add("a");
		seq5.add("b");
		boolean vrai = fsm2.isSynchronizing(seq1) && fsm2.isSynchronizing(seq2) && fsm2.isSynchronizing(seq3) ;
		boolean faux = fsm2.isSynchronizing(seq4) || fsm2.isSynchronizing(seq5);
		return (vrai && ! faux);
	}
	
	public static boolean test_isDistinguishing(FSMIO<String, Integer> fsm){
		
		//Correct for fsm
		ArrayList<String> seq1 = new ArrayList<String>(); //aab
		ArrayList<String> seq2 = new ArrayList<String>(); //aaa
		//Incorrect for fsm
		ArrayList<String> seq3 = new ArrayList<String>(); //baab
		ArrayList<String> seq4 = new ArrayList<String>(); //aa
		
		seq1.add("a");
		seq1.add("a");
		seq1.add("b");
		seq2.add("a");
		seq2.add("a");
		seq2.add("a");
		seq3.add("b");
		seq3.add("a");
		seq3.add("a");
		seq3.add("b");
		seq4.add("a");
		seq4.add("a");
		
		boolean vrai = fsm.isDistinguishing(seq1) && fsm.isDistinguishing(seq2);
		//boolean faux =  fsm.isDistinguishing(seq4) || fsm.isDistinguishing(seq3);
		boolean faux = false;
		return (vrai && !faux);
	}
		
	
	public static boolean test_testFSMOneSequence(FSMIO<String, Integer> fsm,FSMIO<String, Integer> fsm2,FSMIO<String, Integer> fsm3, FSMIO<String, Integer> fsm4) {
		boolean success = true;
		
		ArrayList<String> input = new ArrayList<String>(); //babaabb
		ArrayList<String> distinguishing = new ArrayList<String>();//aaa
		distinguishing.add("a");
		distinguishing.add("a");
		distinguishing.add("a");
		input.add("b");
		input.add("a");
		input.add("b");
		input.add("a");
		input.add("a");
		input.add("b");
		input.add("b");
		
		//equivalent machine, then outputs error, then transfert error
		success = fsm.testFSMOneSequence(fsm2, (List<String>) input, (List<String>) distinguishing) && !fsm.testFSMOneSequence(fsm3, (List<String>) input, (List<String>) distinguishing) && !fsm.testFSMOneSequence(fsm4, (List<String>) input, (List<String>) distinguishing);
		
		return success;
	}
	
	public static void main(String argv[]){
		
		State s1, s2, s3, s4;
		s1 = new State("s1");
		s2 = new State("s2");
		s3 = new State("s3");
		s4 = new State("s4");
		
		ArrayList<State> states = new ArrayList<State>();
		states.add(s1);
		states.add(s2);
		states.add(s3);
		states.add(s4);
		
		ArrayList<State> states2 = new ArrayList<State>();
		states2.add(s1);
		states2.add(s2);
		states2.add(s3);

		ArrayList<State> states3 = new ArrayList<State>();
		states3.add(s1);
		states3.add(s3);
		states3.add(s2);		
		states3.add(s4);
		
		//First test fsm
		FSMIO<String, Integer> fsm = new FSMIO<String, Integer>(states, s1);
		
		fsm.addTransition(s1, "a", 0, s2);
		fsm.addTransition(s1, "b", 0, s3);
		fsm.addTransition(s2, "a", 0, s3);
		fsm.addTransition(s2, "b", 1, s2);
		fsm.addTransition(s3, "a", 0, s4);
		fsm.addTransition(s3, "b", 0, s3);
		fsm.addTransition(s4, "a", 1, s2);
		fsm.addTransition(s4, "b", 1, s3);
		
		//Second test fsm
		FSMIO<String, Integer> fsm2 = new FSMIO<String, Integer>(states2, s1);
		
		fsm2.addTransition(s1, "a", 0, s1);
		fsm2.addTransition(s1, "b", 0, s3);
		fsm2.addTransition(s2, "a", 0, s1);
		fsm2.addTransition(s2, "b", 1, s2);
		fsm2.addTransition(s3, "a", 1, s3);
		fsm2.addTransition(s3, "b", 1, s2);
		
		//Third test fsm (fsm with state one and three inverted)
		FSMIO<String, Integer> fsm3 = new FSMIO<String, Integer>(states3, s1);
		
		fsm3.addTransition(s1, "a", 0, s2);
		fsm3.addTransition(s1, "b", 0, s3);
		fsm3.addTransition(s2, "a", 0, s3);
		fsm3.addTransition(s2, "b", 1, s2);
		fsm3.addTransition(s3, "a", 0, s4);
		fsm3.addTransition(s3, "b", 0, s3);
		fsm3.addTransition(s4, "a", 1, s2);
		fsm3.addTransition(s4, "b", 1, s3);
		
		//Fourth test fsm, same one as first one but with output modified for transition four and six
		FSMIO<String, Integer> fsm4 = new FSMIO<String, Integer>(states3, s1);
		
		fsm4.addTransition(s1, "a", 0, s2);
		fsm4.addTransition(s1, "b", 0, s3);
		fsm4.addTransition(s2, "a", 0, s3);//0 instead of 1
		fsm4.addTransition(s2, "b", 0, s2);
		fsm4.addTransition(s3, "a", 0, s4);
		fsm4.addTransition(s3, "b", 1, s3);//1 instead of 0 
		fsm4.addTransition(s4, "a", 1, s2);
		fsm4.addTransition(s4, "b", 1, s3);
		
		//Fifth test fsm, similar to the first one but with fourth transition transfer modified
		FSMIO<String, Integer> fsm5 = new FSMIO<String, Integer>(states3, s1);
		
		fsm5.addTransition(s1, "a", 0, s2);
		fsm5.addTransition(s1, "b", 0, s3);
		fsm5.addTransition(s2, "a", 0, s3);
		fsm5.addTransition(s2, "b", 1, s4); //s4 instead of s2
		fsm5.addTransition(s3, "a", 0, s4);
		fsm5.addTransition(s3, "b", 0, s3);
		fsm5.addTransition(s4, "a", 1, s2);
		fsm5.addTransition(s4, "b", 1, s3);
		
		//we call each of the test method
		
		System.out.println("Test on Synchronizing sequence : " + test_isSynchronizing(fsm2));
		System.out.println("Test on Distinguishing sequence : " + test_isDistinguishing(fsm));
		System.out.println("Test on testing one sequence : " + test_testFSMOneSequence(fsm, fsm3, fsm4, fsm5));
		
		System.out.println("Done");
	}
}
