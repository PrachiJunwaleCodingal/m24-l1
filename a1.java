class Student {
private String name;
public String getName() {
return name;
}
public void setName(String name) {
this.name = name;
}
}
public class a1{
public static void main(String[] args) {
Student s=new Student();
s.setName("Prachi");
System.out.println(s.getName());
}
}