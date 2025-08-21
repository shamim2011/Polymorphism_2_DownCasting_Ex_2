package Com.DownCasting_2;

public class Square extends Shape {
	double side=5.5;
	@Override
	double findArea() {
		double area=side*side;
		return area;
	}
	double findSquarePerimiter() {
		double perimiter=4*side;
		return perimiter;
	}
}
