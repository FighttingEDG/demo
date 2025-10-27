package fun;

public class funClass {
     // 方法1：无参数
     public void print() {
        System.out.println("无参数的方法");
    }

    // 方法2：一个参数
    public void print(int number) {
        System.out.println("一个参数的方法：" + number);
    }

    // 方法3：参数类型不同
    public void print(String message) {
        System.out.println("参数类型不同的方法：" + message);
    }

    // 方法4：参数顺序不同
    public void print(int number, String message) {
        System.out.println("参数顺序不同：" + number + ", " + message);
    }

    // 方法5：参数个数不同
    public void print(int number1, int number2) {
        System.out.println("参数个数不同：" + (number1 + number2));
    }
}
