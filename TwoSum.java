import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

	public static void main(String[] args) 
	{
		int []arr= {3,2,4};
		int target=6;
		System.out.println(Arrays.toString(isTwoSum(arr,target)));
	}
	public static int[] isTwoSum(int []a,int t)
	{
		if (a == null || a.length < 2)	return new int[]{-1};
		
		Map<Integer,Integer> m=new HashMap<>();
		for(int i=0;i<a.length;i++)
		{
			int current=a[i];
			int need=t-current;
			if(m.containsKey(need))
			{
				return new int[]{m.get(need),i};
			}
			m.put(current, i);
		}
		
		return new int[]{-1};
	}
}
