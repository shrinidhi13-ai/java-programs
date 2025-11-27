public class sum_a{
    public static void main(String[] args){
        int sum=0;
        int numbers[]={1,2,3,4,5};
        for(int num:numbers){
            sum=sum+num;
        }
        int average=sum/numbers.length;
        System.out.println("thr sum of the elements of array: "+sum);
        System.out.println("the average: "+average);

    }
    
}