// 引擎类
class Engine {
    void start() {
        System.out.println("引擎启动中");
    }
}

class Car {
    // 组合：Car 里有一个 Engine 对象
    private Engine engine;

    public Car() {
        // 初始化引擎
        this.engine = new Engine();
    }

    void drive() {
        engine.start();// 组合的关键：使用 Engine 的方法
        System.out.println("汽车行驶中");
    }
}

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.drive();
    }
}
