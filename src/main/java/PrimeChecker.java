
public class PrimeChecker 
{
	public boolean isPrime(int n)
	{
		boolean flag=true;
		for(int i=2;i<n;i++)
		{
			if(n%i==0)
			{
				flag=false;
				break;
			}
		}
		return flag;
	}
	public static void main(String[] args) 
	{
		PrimeChecker pc=new PrimeChecker();
		System.out.println(pc.isPrime(12));
	}
}
