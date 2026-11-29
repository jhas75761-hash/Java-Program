public class Rect {
    public static void main(String[] args) {
        Rect r1 = new Rect();
        r1.length = 10;
        r1.breadth = 20;
        Rect r2 = new Rect();
        r2.length = 30;
        r2.breadth = 40;
         
        System.out.println("Rectangle 1:");
        r1.display();
        System.out.println("Rectangle 2:");
        r2.display();
    }
    int length;
    int breadth;
    int area(){
        return length * breadth;
    }
    int perimeter(){
        return 2 * (length + breadth);
    }
    void display(){
        System.out.println("length is:"+ length);
        System.out.println("breadth is:"+ breadth);
        System.out.println("area is :" + area());
        System.out.println("perimeter is :"+ perimeter());
        System.out.println("--------------------");
    }
    
}
