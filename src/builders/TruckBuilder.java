package builders;

import Cars.Truck;
import commponents.Cartype;
import commponents.Engine;
import commponents.Trasmission;

public class TruckBuilder implements IBuilder {
	private Cartype cartype;
	private int assenst;
	private Engine engine;
	private Trasmission tr;

	@Override
	public void setCartype(Cartype type) {
		// TODO Auto-generated method stub
		this.cartype = type;
	}

	@Override
	public void setassenst(int assenst) {
		// TODO Auto-generated method stub
		this.assenst = assenst;
	}

	@Override
	public void setTrasmission(Trasmission transmission) {
		// TODO Auto-generated method stub
		this.tr = transmission;
	}

	@Override
	public void setEngine(Engine engine) {
		// TODO Auto-generated method stub
		this.engine = engine;
	}

	public Truck getResults() {
		return new Truck(cartype, assenst, engine, tr);
	}

}
