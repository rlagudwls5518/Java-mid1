package object.tostring;

public class ToStringMain2 {

    public static void main(String[] args) {
        Car car = new Car("차1");
        Dog dog = new Dog("개1",2);
        Dog dog2 = new Dog("개2",5);

        System.out.println("1 단순 toString 호출");
        System.out.println(car.toString());
        System.out.println(dog.toString());
        System.out.println(dog2.toString());

        System.out.println("2. pringln 내부에서 toString 호출");
        System.out.println(car);
        System.out.println(dog);
        System.out.println(dog2);

        System.out.println("3 Object 다형성 활용");
        ObjectPrinter.printer(car);
        ObjectPrinter.printer(dog);
        ObjectPrinter.printer(dog2);

        String refValue = Integer.toHexString(System.identityHashCode(car));
        //참조값이 오버라이딩 되어있으면 이렇게해서 참조값 16진수로 볼 수 있다

    }
}
