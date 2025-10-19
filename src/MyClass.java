public class MyClass {

    String firstName;
    String lastName;
    int age;
    String[] peaksoftLessons;
    String favoriteFood;


    public MyClass(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public MyClass(String firstName, String lastName, int age, String favoriteFood, String[] peaksoftLessons) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.favoriteFood = favoriteFood;
        this.peaksoftLessons = peaksoftLessons;

    }
}
