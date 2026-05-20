class Vcube{
int id;
String name;
void display(){
 System.out.println(id);
 System.out.println(name);
}
 
public static void main(String[] args){
 System.out.println("welcome to vcube");
 Vcube v=new Vcube();
 v.id=16;
 v.name="Venkata Reddy";
 v.display();
 }
}