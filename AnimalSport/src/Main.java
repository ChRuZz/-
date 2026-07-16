
interface Runnable  {
    void run();
}

interface Swimmable {
    void swim();
}

interface Flyable {
    void fly();
}

// 鱼：会游泳，但不会飞和跑
class Fish implements Swimmable {
    @Override
    public void swim() {
        System.out.println("鱼会游泳");
    }

}

// 鸟：实现飞翔和奔跑接口
class Bird implements Flyable, Runnable {
    @Override
    public void fly() {
        System.out.println("鸟会飞翔");
    }

    @Override
    public void run() {
        System.out.println("鸟会奔跑");
    }
}

// 狗：实现奔跑和游泳接口（狗会狗刨）
class Dog implements Runnable, Swimmable {
    @Override
    public void run() {
        System.out.println("狗会奔跑");
    }

    @Override
    public void swim() {
        System.out.println("狗会游泳");
    }
}



public class Main {
    public static void main(String[] args) {
        // 让鱼游泳
        Fish fish = new Fish();
        fish.swim();
        // 让鸟飞翔
        Bird bird = new Bird();
        bird.fly();
        bird.run();
        // 让狗奔跑
        Dog dog = new Dog();
        dog.run();
        dog.swim();// 输出：狗在奔跑
    }
}
