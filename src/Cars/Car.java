package Cars;

import commponents.Cartype;
import commponents.Engine;
import commponents.Trasmission;

public class Car {

	private Cartype cartype;
	private int assenst;
	private Engine engine;
	private Trasmission tr;

	public Car(Cartype cartype, int assents, Engine engine, Trasmission tr) {
		this.cartype = cartype;
		this.assenst = assents;
		this.engine = engine;
		this.tr = tr;

	}

	public Cartype getCartype() {
		return cartype;
	}

	public void setCartype(Cartype cartype) {
		this.cartype = cartype;
	}

	public int getAssenst() {
		return assenst;
	}

	public void setAssenst(int assenst) {
		this.assenst = assenst;
	}

	public Engine getEngine() {
		return engine;
	}

	public void setEngine(Engine engine) {
		this.engine = engine;
	}

	public Trasmission getTr() {
		return tr;
	}

	public void setTr(Trasmission tr) {
		this.tr = tr;
	}

}
