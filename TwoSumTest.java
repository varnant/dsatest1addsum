class TwoSumTest{
public static int[] twoSum(int[] numbers,int target){
for(int i=0;i<numbers.length;i++){
for(int j=i+1;j<numbers.length;j++){
if(numbers[i]+numbers[j]==target){
return new int[]{i,j};//matched
}
}
}
return new int[]{-1,-1};//match fails
}

public static void main(String[] arg){
int[] numbers={1,2,3,5};
int target=4;
int[] result=twoSum(numbers,target);
System.out.println(result[0]+","+result[1]);
}
}