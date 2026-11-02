// --------------------------------------------------------- Part 1 : Binary Search Questions! ----------------------------------------------------------------->
// Question 6 : Finding Square root using Binary Search!
// Thinking & Approach : We are looking for the square root of a number X (Lets say 36). Hence, the search space is from 0 to x, so the range is [0, x].
//                     : Binary Search Process : Set the start pointer to 0 and the end pointer to X.
//                                             : Calculate mid = (start + end) / 2.
//                                             : Check if mid * mid == x : If yes, return mid as the square root.
//                                             : If mid * mid > x, it means we need to search for smaller numbers, so we set end = mid - 1.
//                                             : If mid * mid < x, it means we need to search for larger numbers, so we save mid as the potential answer and set start = mid + 1.
//                                             : Repeat these steps until start exceeds end.
//                     : Final Answer : The largest value of mid that satisfies mid * mid < x will be saved in ans.
#include<iostream>
using namespace std;

int squareRoot(int n) {
    int start = 0;
    int end = n;
    int ans = 0;
    while(start <= end) {
        int mid = start + (end - start)/2;
        int square = mid*mid;
        if(square == n) {
            return mid;
        }
        if(square < n) {
            ans = mid;
            start = mid + 1;
        }
        else {
            end = mid - 1;
        }
    }
    return ans;
}

int main() {
    int n;
    cin>>n;
    int sqrt = squareRoot(n);    
    cout<<sqrt;
}

// Upgrading value using the long & long long data types!
#include<iostream>
using namespace std;

int squareRoot(int n) {
    int start = 0;
    int end = n;
    int ans = 0;
    while(start <= end) {
        int mid = start + (end - start)/2;
        long long int square = mid * mid;
        if(square == n) {
            return mid;
        }
        if(square < n) {
            ans = mid;
            start = mid + 1;
        }
        else {
            end = mid - 1;
        }
    }
    return ans;
}

int main() {
    int n;
    cin>>n;
    int sqrt = squareRoot(n);    
    cout<<sqrt;
}

// Question 6.2 : Finding Square root using Binary Search with decimals!
// Thinking & Thought process : Start with the integer part found in step 1.
//                            : Use a small factor (0.1, 0.01, ...) to refine the answer. And keep adding the factor to the current answer as long as (ans + factor)² <= n.
//                            : Repeat this for the number of digits of precision needed.
//                            : This helps us accurately reach closer to the real square root, digit by digit.
#include<iostream>
using namespace std;

int squareRoot(int n) {
    int start = 0;
    int end = n;
    int ans = 0;
    while(start <= end) {
        int mid = start + (end - start)/2;
        long long int square = mid * mid;
        if(square == n) {
            return mid;
        }
        if(square < n) {
            ans = mid;
            start = mid + 1;
        }
        else {
            end = mid - 1;
        }
    }
    return ans;
}

double squareRootAcc(int n, int precision) {
    int IntegerVal = squareRoot(n);

    double factor = 1.0;
    double ans = IntegerVal;
    for(int i = 0; i < precision; i++) {
        factor = factor / 10;
        for(double root = ans; root * root < n; root = root + factor) {
            ans = root;
        }
    }
    return ans;
}

int main() {
    int n;
    cin>>n;
    int precision;
    cin>>precision;
    double sqrt = squareRootAcc(n, precision);    
    cout<<sqrt;
}