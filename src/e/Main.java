package e;

import Cars.Car;
import builders.CarBuild;
import diretor.Diretor;

public class Main {
	public static void main(String[] args) {

		Diretor diretor = new Diretor();

		CarBuild build = new CarBuild();
		diretor.ConstuindoSedan(build);
		Car car = build.getResults();

		System.out.println(car.getCartype());
		System.out.println(car.getEngine());
		System.out.println(car.getAssenst());
	}
}
