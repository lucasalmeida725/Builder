package Cars;

import commponents.Cartype;
import commponents.Engine;
import commponents.Trasmission;

public class Truck {

	private Cartype cartype;
	private int assenst;
	private Engine engine;
	private Trasmission tr;

	public Truck(Cartype cartype, int assenst, Engine engine, Trasmission tr) {

		this.cartype = cartype;
		this.assenst = assenst;
		this.engine = engine;
		this.tr = tr;
	}

	public String results() {
		String truck = "Truck with motor" + engine.getPower();
		return truck;
	}

}
