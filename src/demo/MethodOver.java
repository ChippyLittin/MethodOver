

//method overloading

package demo;

public class MethodOver{
	
void sum(int a) 
{
	int res=a+a;
	System.out.println(res);
}
void sum(float c,int a) 
{
	float cal=c+a;
	System.out.println(cal);
}
void sum(int i,float j)
{
	float h=i+j;
	System.out.println(h);
}
void sum(double s) {
	 double r=s+s;
	 System.out.println(r);
}
void sum(int a,int c) {
	int j=a+c;
	 System.out.println(j);
}
void sum(String n,String m) {
	String c=n+""+m;
	System.out.println(c);
}

	public static void main(String[] args) {
		MethodOver ob=new MethodOver();
		ob.sum(3);
        ob.sum(1.2f,2);
        ob.sum(3,1.8f);
        ob.sum(10.75);
        ob.sum(2,8);
        ob.sum("chippy","littin");

	}

}
