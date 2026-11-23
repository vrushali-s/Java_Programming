import java.util.Scanner;

class Digit
{
    public int countDigits(int iNo)
    {
        int iCountDigits = 0;

        if(iNo < 0)
        {
            iNo = -iNo;
        }
        while(iNo != 0)
        {
            iCountDigits++;            
            iNo = iNo / 10;                               
        }
        return iCountDigits;
    }
}

class program127
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);
        Digit digit = new Digit();
        int iResult = 0;

        System.out.println("Enter number : ");
        int iValue = scanner.nextInt();

        iResult = digit.countDigits(iValue);

        System.out.println("Count of digits : " + iResult);
    }
}