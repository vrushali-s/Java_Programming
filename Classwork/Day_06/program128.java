import java.util.Scanner;

class Digit
{
    public int sumDigits(int iNo)
    {
        int iDigit = 0;
        int iSumDigits = 0;

        if(iNo < 0)
        {
            iNo = -iNo;
        }
        while(iNo != 0)
        {
            iDigit = iNo % 10;
            iSumDigits = iSumDigits + iDigit;         
            iNo = iNo / 10;                               
        }
        return iSumDigits;
    }
}

class program128
{
    public static void main(String A[])
    {
        Scanner scanner = new Scanner(System.in);
        Digit digit = new Digit();
        int iResult = 0;

        System.out.println("Enter number : ");
        int iValue = scanner.nextInt();

        iResult = digit.sumDigits(iValue);

        System.out.println("Sum of digits : " + iResult);
    }
}