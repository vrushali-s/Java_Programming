import java.util.Scanner;

class Numbers
{
    boolean check(int arr[], int iNo)
    {
        int iCnt = 0;
        boolean bFlag = false;

        for(iCnt = 0; iCnt < arr.length; iCnt++)
        {
            if(arr[iCnt] == iNo)
            {
                bFlag = true;
                break;
            }
        }

        return bFlag;
    }
}

class program30_1
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        Numbers numbers = new Numbers();

        int iSize = 0, iCnt = 0, iValue = 0;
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

        if(numbers.check(p,iValue))
        {
            System.out.println(iValue + " is present");
        }
        else
        {
            System.out.println(iValue + " is not present");
        }


    }
}