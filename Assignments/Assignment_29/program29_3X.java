import java.util.Scanner;

class Numbers
{
    boolean check(int arr[])
    {
        boolean bFlag = false;
        int iStart = 0, iEnd = 0;

        iStart = 0;
        iEnd = arr.length - 1;

        while(iStart <= iEnd) 
        {
            if((arr[iStart] == 11) || (arr[iEnd] == 11))
            {
                bFlag = true;
                break;
            }    

            iStart++;
            iEnd--;
        }

        return bFlag;    
    }
}

class program29_3X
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