//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String[] lessons = {"OOP","Loop","Constructor","Array","Methods","Foreach"};

        MyClass myClass1 = new MyClass("Айдана","Туратбекова",18, "Макароны по-флотски", lessons);
        System.out.println("firstName: "+myClass1.firstName+"\nlastName: "+myClass1.lastName
                +"\nage: "+myClass1.age+"\nfavoriteFood: "+ myClass1.favoriteFood+"\nlessons: ");
        for(String lesson : lessons) {
            System.out.print(lesson+",");
        }

        System.out.println();
        System.out.println();
        MyClass myClass2 = new MyClass("Aidana","Turatbekova");
        System.out.println("firstName: "+myClass2.firstName+"\nlastName: "+myClass2.lastName);





    }
}