import java.util.Scanner;

class Numbers
{
    boolean check(int arr[])
    {
        int iCnt = 0;
        boolean bFlag = false;

        for(iCnt = 0; iCnt < arr.length; iCnt++)
        {
            if(arr[iCnt] == 11)
            {
                bFlag = true;
                break;
            }
        }

        return bFlag;
    }
}

class program29_3
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        Numbers numbers = new Numbers();

        int iSize = 0, iCnt = 0;
        int p[] = null;
        boolean bRet = false;
        
        System.out.println("Enter the number of elements : ");
        iSize = scanner.nextInt();

        p = new int[iSize];

        System.out.println("Enter elements :");
        for(iCnt = 0; iCnt < iSize; iCnt++)
        {
            p[iCnt] = scanner.nextInt();
        }

        bRet = numbers.check(p);
        
        if(bRet)
        {
            System.out.println("11 is present");
        }
        else
        {
            System.out.println("11 is absent");
        }


    }
}