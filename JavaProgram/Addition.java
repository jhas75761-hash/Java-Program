public class Addition {
    public static void main(String[] args) {
        int sum  = 0;
        Arithemetic obj = new Arithemetic();
        sum =obj.addition(10,20);
        System.out.println("sum:"+sum);
    }}
    class Arithemetic{
        int multiply=1;
        Arithemetic() {
            System.out.println("inside default constructor");
        }
        Arithemetic(int x,int y) {
            System.out.println("inside parameterized constructor");
        
        }
        
    
    int addition(int x,int y){
        return x + y;      
    }
}

    

