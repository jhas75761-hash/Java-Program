public class MethodOverloading {
    public static void main(String[] args) {

        MethodOverloading obj = new MethodOverloading();

        int sum1 = obj.addition(10, 20, 30);

        System.out.println("Sum = " + sum1);
    }


    int addition(int i, int j, int k) {
        return i + j + k;
        
    }
}

class MethodOverload {

    int addition(int x, int y) {
        return x + y;
    }

    int addition(int x, int y, int z) {
        return x + y + z;
    }

    double addition(double x, double y) {
        return x + y;
    }

    double addition(double x, double y, double z) {
        return x + y + z;
    }
    
}