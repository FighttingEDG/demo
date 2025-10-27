## 注意事项

- 静态方法不能直接调用非静态方法，可以创建实例调用或者把方法改为静态方法

---

## 方法

### 前缀

1. 访问修饰符:
   - public：任何地方都可以访问
   - private：只能在类内部访问
   - protected：同包内和子类可以访问
   - default（不写）：同包内可以访问

2. static ：
   - 表示这是一个静态方法
   - 不需要创建类的实例就可以直接通过类名调用
3. 返回值类型：
   - void：表示方法没有返回值，如 `play`
   - 具体类型（如 Integer）：表示方法必须返回指定类型的值

---

## 类

### 外部类

可以直接实例化

### 继承

普通类：可以不重写，也可以重写

抽象类(abstract class)或者接口(除非是default方法)：必须重写

### 多态

其实就是在一个类里面允许定义重名的方法，但是参数要不一样；或者允许重写方法，但是需要保持方法名，参数，返回值都一样。

**多态** 是指不同类的对象可以用同一接口进行操作，调用相同的方法时，不同的对象会表现出不同的行为。

1. 方法重载：方法名字相同，但参数不同(个数，类型，顺序不同)

2. 方法重写：子类重写父类的方法，方法名，参数，返回值都一样

3. 对象多态（父类引用指向子类对象）-----Animal a = new Dog();  // 父类引用指向子类对象

   ```java
   class Animal {
       void makeSound() {
           System.out.println("动物在叫");
       }
   }
   
   class Dog extends Animal {
       @Override
       void makeSound() {
           System.out.println("狗在汪汪叫");
       }
   }
   
   public class Main {
       public static void main(String[] args) {
           Animal a = new Dog();  // 父类引用指向子类对象
           a.makeSound(); // 调用的是 Dog 里的 makeSound()
       }
   }
   ```

### 封装

其实就是把变量私有化private，使用get,set方法修改。

### 抽象(abstract)

不能实例化，必须被继承且实现方法。也就是先继承在new

**抽象** 是隐藏实现细节，只暴露必要的功能或接口。通过抽象类或接口实现，具体实现留给子类。

### 接口

其实就是先定义没有方法体的方法，然后通过实现，重写方法，再调用。

**接口** 是一种抽象类型，它可以被类实现，类必须提供接口中的所有方法的实现。

### 组合

面向对象编程OOP

**组合** 是通过在一个类中包含另一个类的实例来复用代码，而不是通过继承。

优点：

1.	**比继承更灵活**：组合比继承更易于扩展，不会受到继承层级的限制。

2.	**降低耦合**：修改一个类不会影响另一个类，增强了代码的可维护性。

3.	**支持运行时变化**：可以在运行时动态替换组件（多态特性）。

4.	**避免“菱形继承”问题**：Java 不支持多继承，而组合可以很好地解决这个问题。

```java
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

```

 **Car 不是 Engine，但 Car 里面有 Engine**（**组合关系**）。

