import java.util.Scanner;

class Numbers
{
    int frequency(int arr[])
    {
        int iCnt = 0, iFreq = 0;

        for(iCnt = 0; iCnt < arr.length; iCnt++)
        {
            if(arr[iCnt] == 11)
            {
                iFreq++;
            }
        }

        return iFreq;
    }
}

class program29_4
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        Numbers numbers = new Numbers();

        int iSize = 0, iCnt = 0;
        int p[] = null;
        
        System.out.println("Enter the number of elements : ");
        iSize = scanner.nextInt();

        p = new int[iSize];

        System.out.println("Enter elements :");
        for(iCnt = 0; iCnt < iSize; iCnt++)
        {
            p[iCnt] = scanner.nextInt();
        }

        System.out.println("Frequency of 11 is : " + numbers.frequency(p));
      


    }
}