package diretor;

import builders.IBuilder;
import commponents.Cartype;
import commponents.Engine;
import commponents.Trasmission;

public class Diretor {

	public void ConstuindoSedan(IBuilder builder) {
		builder.setCartype(Cartype.Sendan);
		builder.setassenst(4);
		builder.setEngine(new Engine(1600));
		builder.setTrasmission(Trasmission.manual);
	}
	public void ConstuindoTruck(IBuilder builder) {
		builder.setCartype(Cartype.truck);
		builder.setassenst(2);
		builder.setEngine(new Engine(2000));
		builder.setTrasmission(Trasmission.automatico);
	}
}
