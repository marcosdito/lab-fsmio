package TestFSMIO;

import java.util.ArrayList;
import java.util.List;

import FSMIO.FSMIO;

public class TestConformiteCafe {

	public static void main(String[] args) {
		FSMIO<String, String> spec = new FSMIO<String, String>("coffeemachine.ser");
		FSMIO<String, String> iut = new FSMIO<String, String>("coffeemachineIUT.ser");

		// "cancel" rend la monnaie inseree : void depuis start, 10 depuis s10, 20 depuis s20
		List<String> dist = new ArrayList<String>();
		dist.add("cancel");
		System.out.println("cancel distinguante pour la spec ? " + spec.isDistinguishing(dist));

		boolean conforme = ConformityTester.testAllTransitions(spec, iut, dist);
		System.out.println(conforme ? "==> coffeemachineIUT est CONFORME a coffeemachine"
				: "==> coffeemachineIUT N'EST PAS conforme a coffeemachine");
	}
}