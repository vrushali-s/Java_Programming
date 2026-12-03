import java.util.Scanner;

class Numbers
{
    void range(int arr[], int iStart, int iEnd)
    {
        int iCnt = 0;

        if(iStart > iEnd)
        {
            System.out.println("Improper starting & ending positions");
            return;
        }
        for(iCnt = 0; iCnt < arr.length; iCnt++)
        {
            if((arr[iCnt] >= iStart) && (arr[iCnt] <= iEnd))
            {
                System.out.println(arr[iCnt]);
            }
        }
    }
}

class program30_4
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        Numbers numbers = new Numbers();

        int iSize = 0, iCnt = 0, iValue1 = 0, iValue2 = 0;
        int p[] = null;
        
        System.out.println("Enter the number of elements : ");
        iSize = scanner.nextInt();

        try
        {
            p = new int[iSize];
        }
        catch(OutOfMemoryError e)
        {
            System.out.println("Unable to allocate memory");
            return;
        }

        System.out.println("Enter " + iSize + " elements :");
        for(iCnt = 0; iCnt < iSize; iCnt++)
        {
            p[iCnt] = scanner.nextInt();
        }

        System.out.println("Enter starting point : ");
        iValue1 = scanner.nextInt();

        System.out.println("Enter ending point : ");
        iValue2 = scanner.nextInt();

        numbers.range(p,iValue1, iValue2);


    }
}