public class User{
    private String name;
    private int age;
    private String hobby;
    public User(String name, int age){
        this.name = name;
        this.age = age;
    }
    public void DisplayInfo(String name, int age){
        System.out.println("Hello " + name + " you are " + age + " years old!");
    }
    public void DisplayInfo(String name, int age, String hobby){
        this.hobby = hobby;
        System.out.println("Hello " + name + " you are " + age + " years old! And your favorite hobby is: " + hobby + ".");
    }
    public void DisplayInfo(String name, int age, String hobby, int retirement){
        int retirementResult = age > retirement ? 0 : retirement - age;

        System.out.println("Hello " + name + " you are " + age + " years old!\n And your favorite hobby is: " + hobby + ".\n" + "Number of years left until retirement: " + retirementResult);
    }
}


