package Com.DownCasting_2;

public class Circle extends Shape {
	double radious=5.5;
	@Override
	double findArea() {
		double area=Math.PI*radious*radious;
		return area;
	}
	double findCirclePerimiter() {
		double perimiter=Math.PI*2*radious;
		return perimiter;
	}
}
