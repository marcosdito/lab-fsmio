package TestFSMIO;

import java.util.ArrayList;
import java.util.List;

import FSMIO.FSMIO;

public class TestConformiteTest {

	public static void main(String[] args) {
		FSMIO<String, String> spec = new FSMIO<String, String>("test.ser");
		FSMIO<String, String> iut = new FSMIO<String, String>("test1.ser");

		List<String> dist = new ArrayList<String>();   // sequence distinguante "b a" (question 3)
		dist.add("b");
		dist.add("a");
		System.out.println("b a distinguante pour la spec ? " + spec.isDistinguishing(dist));

		boolean conforme = ConformityTester.testAllTransitions(spec, iut, dist);
		System.out.println(conforme ? "==> test1 est CONFORME a test" : "==> test1 N'EST PAS conforme a test");
	}
}