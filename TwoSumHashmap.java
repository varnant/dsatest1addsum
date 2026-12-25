import java.util.Map;
import java.util.HashMap;
//using HashMap
class TwoSumHashmap{
public static void main(String[] ar){
int[] numbers={1,2,3,5};
int target=4;
int[] result=Twosum(numbers,target);
System.out.println(result[0]+","+result[1]);
}
static int[] Twosum(int[] numbers,int target){
Map<Integer,Integer> mymap=new HashMap<>();
//for loop
for(int i=0;i<numbers.length;i++){
int result=target-numbers[i];
if(mymap.containsKey(result)){
return new int[]{mymap.get(result),i};
}
mymap.put(numbers[i],i);

}
return new int[]{-1,-1};
}


}