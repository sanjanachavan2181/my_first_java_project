
import java.util.*;
class data1
{

String name,room;
int nights;
 public data1(String name,String room,int nights)
{
 this.name=name;
this.room=room;
this.nights=nights;
}

 
public int cal()
{
int ratePernight;
if(room.equalsIgnoreCase("standard"))
{
  ratePernight=1000;
}
else if(room.equalsIgnoreCase("disux"))
{
   ratePernight=2000;
}
else
{
   System.out.print("invalid");
return 0;
}
return nights * ratePernight;
}
void display_details()
{
System.out.println("name is:"+name);
System.out.println("room is"+room);
System.out.println("nights is"+nights);
System.out.println("calculatebill"+cal()); 
}
}

public class data
{
public static void main(String cp[])
{
Scanner scanner= new Scanner(System.in);
System.out.print("Enter customer name: ");
String name = scanner.nextLine();
System.out.print("Enter customer room type: ");
String room = scanner.nextLine();
System.out.print("Enter customer nights: ");
int nights = scanner.nextInt();
data1 a=new data1(name,room,nights);
a.display_details();
}

}
