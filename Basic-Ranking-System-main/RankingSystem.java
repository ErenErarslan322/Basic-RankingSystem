import java.util.Scanner;


public class  RankingSystem {
    public static int recfunction (int array [],int findnumber ,int order){

    if (order>=array.length)
    return -1;


    if (array[order]==findnumber){
        return order    ;

    }
    return recfunction(array , findnumber, order+1);
    }


    public static void main(String[] args){
       
       Scanner get = new Scanner(System.in);
        int arrlength;
do{
 
 System.out.print("Please enter the array lenght: ");
 
 arrlength = get.nextInt();

 if (arrlength <= 0) {
    System.out.println("Array length cannot be 0 or less than 0! ");
    break;
}

int array[] = new int [arrlength];


 for(int i=0;i<arrlength;i++){
 System.out.print("Please enter the "+(i+1)+". number: ");
 array[i] = get.nextInt();
 }

        for(int i = 0 ; i < array.length;i++)
    {
        for(int j = i+1 ; j< array.length;j++)
        {
            if(array[i] < array[j])
            {
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
    }

System.out.print("Enter the number to find the order: ");
int findnumber = get.nextInt();


int order = recfunction(array, findnumber , 0);

if(order!= -1){
    System.out.print(findnumber +" is at: "+(order+1)+". order");
}
else
System.out.print(findnumber +" cannot be found");

break;

}while(arrlength != 0);

get.close();
    }
}