class Animal {
private String name;
Animal() {
this("Unknown Animal"); // this() chaining
}
Animal(String name) {
this.name = name;
}
void eat() {
System.out.println(name + " is eating.");
}
public String getName() { return name; }
}
class Dog extends Animal {
Dog() {
super(); // Calls Animal() which calls Animal(String)
}
Dog(String name) {
super(name); // Directly call parameterized constructor
}
void bark() {
System.out.println(getName() + " is barking.");
}
}
public class Main {
public static void main(String[] args) {
Dog d1 = new Dog();
Dog d2 = new Dog("Buddy");
d1.eat(); d1.bark();
d2.eat(); d2.bark();
}
}