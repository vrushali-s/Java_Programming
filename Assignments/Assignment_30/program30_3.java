import java.util.Scanner;

class Numbers
{
    int lastOccurence(int arr[], int iNo)
    {
        int iCnt = 0, iResult = 0;

        for(iCnt = 0, iResult = -1; iCnt < arr.length; iCnt++)
        {
            if(arr[iCnt] == iNo)
            {
                iResult = iCnt;
            }
        }

        return iResult;
    }
}

class program30_3
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        Numbers numbers = new Numbers();

        int iSize = 0, iCnt = 0, iValue = 0, iRet = 0;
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

        System.out.println("Enter number : ");
        iValue = scanner.nextInt();

        iRet = numbers.lastOccurence(p, iValue);

        if(iRet == -1)
        {
            System.out.println("There is no such number");
        }
        else
        {
            System.out.println("Last occurence of number is : " + iRet);
        }


    }
}