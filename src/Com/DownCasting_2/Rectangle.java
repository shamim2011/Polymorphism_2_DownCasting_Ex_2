package Com.DownCasting_2;

public class Rectangle extends Shape {
	double len=5.5,breath=8.5;
	@Override
	double findArea() {
		double area=len*breath;
		return area;
	}
	double findRectanglePerimiter() {
		double perimiter=2*(breath+len);
		return perimiter;
	}
}
