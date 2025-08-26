package builders;

import Cars.Car;
import commponents.Cartype;
import commponents.Engine;
import commponents.Trasmission;

public class CarBuild implements IBuilder {

	private Cartype cartype;
	private int assenst;
	private Engine engine;
	private Trasmission tr;

	@Override
	public void setCartype(Cartype type) {
		this.cartype = type;

	}

	@Override
	public void setassenst(int assenst) {
		this.assenst = assenst;

	}

	@Override
	public void setTrasmission(Trasmission transmission) {
		this.tr =transmission ;

	}

	@Override
	public void setEngine(Engine engine) {
		this.engine = engine;

	}

	public Car getResults() {
		return new Car(cartype, assenst, engine, tr);
	}

}
