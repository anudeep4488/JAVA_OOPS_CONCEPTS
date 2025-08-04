// //1. To Differentiate Between Instance Variable and Parameter
// class Student {
//     String name;

//     // Constructor with parameter
//     Student(String name) {
//         this.name = name; // 'this.name' is the instance variable, 'name' is the parameter
//     }

//     void display() {
//         System.out.println("Student name: " + name);
//     }

//     public static void main(String[] args) {
//         Student s = new Student("Anudeep");
//         s.display();
//     }
// }


// 2. To Call One Constructor from Another
//You are not passing it from outside — you are writing it inside the constructor as a default value.
class Student1{
    String name;
    int age;

    // First constructor
    Student1(String name) {
        this(name, 18); // calls the second constructor
    }

    // Second constructor
    Student1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name + " is " + age + " years old.");
    }

    // here thos will replace with the currect object
    /*here  to avoid repitative task like 
      obj.id=1;
      obj.name="anudeep";
      obj.age =18;
      --> if there is more properties ,wrriing every time like this make complex and repitation to avoid we use this keyword
      
      
     */
    

    public static void main(String[] args) {
        Student1 s = new Student1("Anudeep");
        s.display();
    }
}
