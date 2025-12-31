class abc
{
  public static void main(String cp[])

{
int c, a=1,b=20;
try
{
c=a/b;
System.out.print(c);
}
catch(NullPointer Exception e)
{
  System.out.print(e);
}
finally
{
  System.out.print("finally");
}
}