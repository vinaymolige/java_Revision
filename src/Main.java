//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main extends OOPExample{
    public static void main(String[] args) {
        OOPExample s1 = new OOPExample();
        s1.setAge(25);
        s1.setId(123);
        s1.setName("Molige Vinay");
        s1.setPhoneNumber(6309667905L);
        s1.displayInfo();
        Main s2 = new Main();
        s2.displayInfo();
    }
    void displayInfo() {
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Phone Number: " + getPhoneNumber());
    }
}
