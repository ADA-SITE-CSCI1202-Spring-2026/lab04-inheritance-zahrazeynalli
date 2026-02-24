public class Main{
    public static void main(String[] args){
        Person p1= new Person("Zahra", "Jalilova", "Female");
        Person p2= new Person("Zahra", "Jalilova", "Female");

        System.out.println(p1);
        System.out.println("Are persons equal? " + p1.equals(p2));
        
        Teacher t1= new Teacher("Jeyhuna", "Aliyeva", "Female", "Language", "English");
        Teacher t2= new Teacher("Jeyhuna", "Aliyeva", "Female", "Language", "English");
        System.out.println(t1);
        System.out.println("Are teachers equal? " + t1.equals(t2));
    }
}