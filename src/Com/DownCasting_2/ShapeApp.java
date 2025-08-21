package Com.DownCasting_2;

public class ShapeApp {
	public static void doActivity(Shape sh) {   // sh=sq   ,  sh=cl    ,   sh=rc
		sh.draw();
		if(sh instanceof Square) {
			System.out.println("Area of Square is "+sh.findArea());
			System.out.println("Perimiter of Square is "+((Square)(sh)).findSquarePerimiter());
		}
		else if(sh instanceof Circle) {
			System.out.println("Area of Circle is "+sh.findArea());
			System.out.println("Perimiter of Circle is "+((Circle)(sh)).findCirclePerimiter());
		}
		else {
			System.out.println("Area of Rectangle is "+sh.findArea());
			System.out.println("Perimiter of Rectangle is "+((Rectangle)(sh)).findRectanglePerimiter());
		}
		
	}
	public static void main(String[] args) {
		
		Square sq=new Square();
		
		Circle cl=new Circle();
		
		Rectangle rc=new Rectangle();
		
		doActivity(sq);
		System.out.println("-------------------------------");
		doActivity(cl);
		System.out.println("-------------------------------");
		doActivity(rc);
		
		
		
		
		////// Old and Other Method
//		Shape sh;
//		sh=new Square();
//		sh.draw();
//		System.out.println("Area of Square is "+sh.findArea());
//		System.out.println("Perimiter of Square is "+((Square)(sh)).findSquarePerimiter());
//		System.out.println("------------------------");
//		
//		sh=new Circle();
//		sh.draw();
//		System.out.println("Area of Square is "+sh.findArea());
//		System.out.println("Perimiter of Circle is "+((Circle)(sh)).findCirclePerimiter());
//		System.out.println("------------------------");
//
//		sh=new Rectangle();
//		sh.draw();
//		System.out.println("Area of Square is "+sh.findArea());
//		System.out.println("Perimiter of Rectangle is "+((Rectangle)(sh)).findRectanglePerimiter());
	}

}
