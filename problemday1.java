public  class problemday1 {
    //1. Print all numbers from 1 to 10 using a loop.
    public static void print1_10(){
        //This For loop
        System.out.println("This forloop") ;
        for(int i = 1 ; i<= 10 ; i++){
            System.out.print( i + " ") ;
        }
        System.out.println("") ;
        //This is While loop
        System.out.println("This Whileloop") ;
        int count = 1 ;
        while(count <= 10 ){
            System.out.print(   count + " ") ;
                    count +=1 ;
        }
        System.out.println("");

    }
    //2. Print numbers from 10 down to 1 in reverse order.
    public  static void print10_1(){
        //This For loop
        System.out.println("This forloop") ;
        for (int i = 10 ; i >= 1 ; i--){
            System.out.print( i + " ") ;
        }
        System.out.println("") ;
        //This is While loop
        System.out.println("This Whileloop") ;
        int count = 10 ;
        while(count >= 1 ){
            System.out.print(  count + " ") ;
            count -=1 ;
        }
        System.out.println("") ;
    }
    //3. Print all even numbers between 1 and 100.

    public static void printEvenNum(){
        System.out.println("This forloop") ;
        for (int i = 1 ; i <= 100 ; i++){
            if (i % 2 == 0){
                System.out.print( i + " ") ;
            }

        }
        System.out.println("") ;
        //This is While loop
        System.out.println("This Whileloop") ;
        int count = 1 ;
        while(count <= 100 ){
            if (count % 2 == 0){
                System.out.print(  count + " ") ;
             }

            count +=1 ;
        }
        System.out.println("") ;
    }
    //4. Print all odd numbers between 1 and 100.
    public static void printOddNum(){
        System.out.println("This forloop") ;
        for (int i = 1 ; i <= 100 ; i++){
            if (i % 2 != 0){
                System.out.print( i + " ") ;
            }

        }
        System.out.println("") ;
        //This is While loop
        System.out.println("This Whileloop") ;
        int count = 1 ;
        while(count <= 100 ){
            if (count % 2 != 0){
                System.out.print(  count + " ") ;
            }

            count +=1 ;
        }
        System.out.println("") ;
    }

    //5. Print the multiplication table of a given number from n × 1 to n × 10.
    public static void printMulti(int n ){
        System.out.println("This forloop") ;
        for (int i = 1 ; i <= 10 ; i++){
                System.out.println(  n + "*" + i + "=" + n * i) ;
        }
        System.out.println("") ;
        //This is While loop
        System.out.println("This Whileloop") ;
        int count = 1 ;
        while(count <= 10 ){
            System.out.println( n + "*" + count + "=" + n * count) ;
            count +=1 ;
        }
        System.out.println("") ;
    }

    //6. Calculate and print the sum of the first n natural numbers.
    public static void printNaturalNum(int n ){
        //This For loop
        System.out.println("This forloop") ;
        int sum = 0 ;
        for(int i = 1 ; i<= n ; i++){
            sum += i ;

        }
        System.out.print( sum + " ") ;
        System.out.println("") ;
        //This is While loop
        System.out.println("This Whileloop") ;
        int total = 0 ;
        int count = 1 ;
        while(count <= n ){
            total += count ;
            count +=1 ;
        }
        System.out.print( total + " ") ;
        System.out.println("");

    }
    //7. Calculate the sum of all even numbers from 1 up to n.
    public static void printEvenSum(int n){
        System.out.println("This forloop") ;
        int sum = 0 ;
        for (int i = 1 ; i <= n ; i++){
            if (i % 2 == 0){
                sum += i ;
            }
        }
        System.out.println( sum + " ") ;
        System.out.println("") ;
        //This is While loop
        System.out.println("This Whileloop") ;
        int count = 1 ;
        int total = 0 ;
        while(count <= n  ){
            if (count % 2 == 0){
                total += count ;
            }

            count +=1 ;
        }
        System.out.print( total + " ") ;
        System.out.println("") ;
    }

    //8. Calculate the sum of all odd numbers from 1 up to n.
    public static void printoddSum(int n){
        System.out.println("This forloop") ;
        int sum = 0 ;
        for (int i = 1 ; i <= n ; i++){
            if (i % 2 != 0){
                sum += i ;
            }
        }
        System.out.println( sum + " ") ;
        System.out.println("") ;
        //This is While loop
        System.out.println("This Whileloop") ;
        int count = 1 ;
        int total = 0 ;
        while(count <= n  ){
            if (count % 2 != 0){
                total += count ;
            }

            count +=1 ;
        }
        System.out.print( total + " ") ;
        System.out.println("") ;
    }
    //9. Calculate and print the factorial of a given number.
    public static void printfactorialNum(int n ){
        //This For loop
        System.out.println("This forloop") ;
        int sum = 1 ;
        for(int i = 1 ; i<= n ; i++){
            sum *= i ;

        }
        System.out.print( sum + " ") ;
        System.out.println("") ;
        //This is While loop
        System.out.println("This Whileloop") ;
        int total = 1 ;
        int count = 1 ;
        while(count <= n ){
            total *= count ;
            count +=1 ;
        }
        System.out.print( total + " ") ;
        System.out.println("");

    }
    //10. Find and print the product of all digits of a given number.
    public  static  void productDigit(int n) {

        System.out.println("This forloop") ;
        int sum = 1 ;
        int duplicate = n ;
        for(int i = duplicate ; duplicate > 0 ; i++){
            int rev = duplicate % 10 ;
            sum *= rev ;
            duplicate /= 10 ;
        }
        System.out.print( sum + " ") ;
        System.out.println("") ;

        System.out.println("This Whileloop") ;
        int copy = n ;
        int product = 1 ;
        while (copy > 0) {
            int store = copy % 10 ;
            product *= store ;
            copy /= 10 ;
        }
        System.out.println(product);
    }

    //11. Count and print the total number of digits in a given number.
    public  static  void totalCount(int n) {

        System.out.println("This forloop") ;
        int sum = 0  ;
        int duplicate = n ;
        for(int i = duplicate ; duplicate > 0 ; i++){
            int rev = duplicate % 10 ;
            sum += 1 ;
            duplicate /= 10 ;
        }
        System.out.print( sum + " ") ;
        System.out.println("") ;

        System.out.println("This Whileloop") ;
        int copy = n ;
        int product = 0 ;
        while (copy > 0) {
            int store = copy % 10 ;
            product += 1 ;
            copy /= 10 ;
        }
        System.out.println(product);
    }

    //12. Reverse the given number and print the reversed value.
    public  static  void revDigit(int n) {

        System.out.println("This forloop") ;
        int sum = 0 ;
        int duplicate = n ;
        for(int i = duplicate ; duplicate > 0 ; i++){
            int rev = duplicate % 10 ;
            sum = sum  * 10 + rev ;
            duplicate /= 10 ;
        }
        System.out.print( sum + " ") ;
        System.out.println("") ;

        System.out.println("This Whileloop") ;
        int copy = n ;
        int product = 0 ;
        while (copy > 0) {
            int store = copy % 10 ;
            product = product  * 10 + store  ;
            copy /= 10 ;
        }
        System.out.println(product);
    }
    //13. Check whether the given number is a palindrome.
    public  static  void palindrome(int n) {

        System.out.println("This forloop") ;
        int sum = 0 ;
        int duplicate = n ;
        for(int i = duplicate ; duplicate > 0 ; i++){
            int rev = duplicate % 10 ;
            sum = sum  * 10 + rev ;
            duplicate /= 10 ;
        }
        if (sum == n){
            System.out.println("palindrome") ;
        }
        System.out.println("") ;

        System.out.println("This Whileloop") ;
        int copy = n ;
        int product = 0 ;
        while (copy > 0) {
            int store = copy % 10 ;
            product = product  * 10 + store  ;
            copy /= 10 ;
        }
        if (product == n){
            System.out.println("palindrome") ;
        }
    }
    //14. Find and print the sum of digits of the given number.
    public  static  void sumDigit(int n) {

        System.out.println("This forloop") ;
        int sum = 0 ;
        int duplicate = n ;
        for(int i = duplicate ; duplicate > 0 ; i++){
            int rev = duplicate % 10 ;
            sum = sum + rev ;
            duplicate /= 10 ;
        }
        System.out.print( sum + " ") ;
        System.out.println("") ;

        System.out.println("This Whileloop") ;
        int copy = n ;
        int product = 0 ;
        while (copy > 0) {
            int store = copy % 10 ;
            product = product + store  ;
            copy /= 10 ;
        }
        System.out.println(product);
    }
    //15. Check whether the given number is an Armstrong number.
    public  static  void armStrong(int n) {

        System.out.println("This forloop") ;
        int sum = 0 ;
        int count = 0 ;
        int duplicate = n ;
        for(int i = duplicate ; duplicate > 0 ; i++){
            count += 1 ;
            duplicate /= 10 ;
        }
        duplicate = n ;
        for(int i = duplicate ; duplicate > 0 ; i++){
            int rev = duplicate % 10 ;
            sum += Math.pow(rev , count) ;
            duplicate /= 10 ;
        }

        if (sum == n){
            System.out.println("ArmStrong ") ;
        }
        else {
            System.out.println(n + " is not an Armstrong number");
        }
        System.out.println("") ;

        System.out.println("This Whileloop") ;


            int original = n;
            int copys = n;
            int counts = 0;

            // Count digits
            while (copys > 0) {
                counts++;
                copys /= 10;
            }

            copys = n;
            int sums = 0;

            // Calculate Armstrong sum
            while (copys > 0) {
                int digit = copys % 10;
                sums += Math.pow(digit, counts);
                copys /= 10;
            }

            // Check
            if (sums == original) {
                System.out.println(n + " is an Armstrong number");
            } else {
                System.out.println(n + " is not an Armstrong number");
            }

    }
    //16. Check whether the given number is a Perfect number.
    public static  void perfectNum(int n ){
        System.out.println("This forloop") ;
        int sum = 0 ;
        for(int i = 1 ; i < n ;i++){
            if(n % i == 0){
                sum += i ;
            }
        }
        if(sum == n){
            System.out.println("Perfect Number");
        }else{
            System.out.println("Not Perfect Number");
        }
        System.out.println("") ;
        System.out.println("This Whileloop") ;
        int total = 0 ;
        int count = 1 ;
        while (count < n){
            if(n % count == 0){
                total += count ;
            }
            count+=1 ;
        }
        if(total == n){
            System.out.println("Perfect Number");
        }else{
            System.out.println("Not Perfect Number");
        }
        System.out.println("") ;

    }
    //17. Print all prime numbers between 1 and 100.

    public static void printPrimeNum() {

        System.out.println("This forloop");

        for (int i = 2; i <= 100; i++) {

            boolean isPrime = true;

            for (int j = 2; j < i; j++) {

                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(i);
            }
        }

        System.out.println("");

        // This is While loop
        System.out.println("This Whileloop");

        int count = 2;

        while (count <= 100) {

            boolean isPrime = true;
            int counts = 2;

            while (counts < count) {

                if (count % counts == 0) {
                    isPrime = false;
                    break;
                }

                counts += 1;
            }

            if (isPrime) {
                System.out.println(count);
            }

            count += 1;
        }

        System.out.println("");
    }

    //18. Check whether the given number is a prime number.
    public static void chechPrime(int n){
        //This For loop
        System.out.println("This forloop") ;
        for(int i = 2 ; i< Math.sqrt(n) ; i++){
            if(n % i != 0){
                System.out.println("Prime");
            } else {
                System.out.println("Not Prime");
            }
        }

        System.out.println("") ;
        //This is While loop
        System.out.println("This Whileloop") ;
        int count = 1 ;
        while(count < Math.sqrt(n) ){
            if(n % count != 0){
                System.out.println("Prime");
            }
            else {
                System.out.println("Not Prime");
            }
            count +=1 ;
        }
        System.out.println("");

    }

    public static void main(String[] args){

        System.out.println("1. Print all numbers from 1 to 10 using a loop.");
        print1_10();

        System.out.println("2. Print numbers from 10 down to 1 in reverse order.");
        print10_1();

        System.out.println("3. Print all even numbers between 1 and 100.") ;
        printEvenNum() ;

        System.out.println("4. Print all odd numbers between 1 and 100.") ;
        printOddNum() ;

        System.out.println("5. Print the multiplication table of a given number from n × 1 to n × 10.") ;
        printMulti(10) ;

        System.out.println("6. Calculate and print the sum of the first n natural numbers.") ;
        printNaturalNum(10);

        System.out.println("7. Calculate the sum of all even numbers from 1 up to n.") ;
        printEvenSum(10);

        System.out.println("8. Calculate the sum of all odd numbers from 1 up to n.") ;
        printoddSum(10) ;

        System.out.println("9. Calculate and print the factorial of a given number.") ;
        printfactorialNum(5) ;

        System.out.println("10. Find and print the product of all digits of a given number.") ;
        productDigit(234);

        System.out.println("11. Count and print the total number of digits in a given number.") ;
        totalCount(234);

        System.out.println("12. Reverse the given number and print the reversed value.") ;
        revDigit(1201);

        System.out.println("13. Check whether the given number is a palindrome.") ;
        palindrome(1001) ;


        System.out.println("14. Find and print the sum of digits of the given number.") ;
        sumDigit(1001);

        System.out.println("15. Check whether the given number is an Armstrong number.") ;
        armStrong(10);

        System.out.println("16. Check whether the given number is a Perfect number.") ;
        perfectNum(10);

        System.out.println("17. Print all prime numbers between 1 and 100.");
        printPrimeNum();

        System.out.println("18. Check whether the given number is a prime number.");
        chechPrime(11);
    }
}

