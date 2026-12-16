package TestFSMIO;

import java.util.ArrayList;
import java.util.List;

import FSMIO.FSMIO;
import FSMIO.State;
import FSMIO.Transition;

public class ConformityTester {

	public static <T1, T2> List<T1> preamble(FSMIO<T1, T2> spec, State target) {
		List<State> file = new ArrayList<State>();
		List<List<T1>> chemins = new ArrayList<List<T1>>();
		List<String> vus = new ArrayList<String>();

		file.add(spec.getInitialState());
		chemins.add(new ArrayList<T1>());
		vus.add(spec.getInitialState().getName());

		for (int k = 0; k < file.size(); k++) {
			State s = file.get(k);
			if (s.equals(target)) {
				return chemins.get(k);
			}
			for (Transition<T1, T2> t : spec.gettf().getTransitions()) {
				if (t.getOrig().equals(s) && !vus.contains(t.getDest().getName())) {
					vus.add(t.getDest().getName());
					List<T1> chemin = new ArrayList<T1>(chemins.get(k));
					chemin.add(t.getTag().getInput());
					file.add(t.getDest());
					chemins.add(chemin);
				}
			}
		}
		return null;
	}

	/** Teste toutes les transitions de spec sur iut. */
	public static <T1, T2> boolean testAllTransitions(FSMIO<T1, T2> spec, FSMIO<T1, T2> iut, List<T1> distSequence) {
		boolean conforme = true;
		for (Transition<T1, T2> t : spec.gettf().getTransitions()) {
			List<T1> sequence = preamble(spec, t.getOrig());
			sequence.add(t.getTag().getInput());

			boolean ok = spec.testFSMOneSequence(iut, sequence, distSequence);
			System.out.println((ok ? "OK     " : "ERREUR ") + t.getOrig() + " --" + t.getTag() + "--> " + t.getDest()
					+ "   sequence testee : " + sequence + " + " + distSequence);
			conforme = conforme && ok;
		}
		return conforme;
	}
}