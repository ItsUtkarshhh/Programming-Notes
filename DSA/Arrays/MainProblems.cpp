// ------------------------------------------------------- Problem 1 ----------------------------------------------------------------------------------------------------------->
// Problem : Largest Element
// Brute Force : Sort the array and return the (n-1)th element of the array.
// Better : Perform a linear traversal and iteratively find the largest value.

// Better :
#include<iostream>
#include<vector>
using namespace std;

int main() {
    int size;
    cin>>size;
    vector<int> v(size);
    for(int i =  0; i < size; i++) {
        cin>>v[i];
    }

    int maxi = INT_MIN;
    for(int i = 0; i < size; i++) {
        maxi = max(maxi, v[i]);
    }

    cout<<"Maximum Value : "<<maxi<<endl;
}

// Alternatives A1 :
#include<iostream>
#include<vector>
using namespace std;

int main() {
    int n;
    cin>>n;
    vector<int> v(n);
    int maxi = INT_MIN;
    for(int i = 0; i<n; i++) {
        cin>>arr[i];
        maxi = max(maxi, arr[i]);
    }
    cout<<maxi;
}

// Alternatives A2 :
#include<iostream>
#include<vector>
#include<set>
using namespace std;

int main() {
    int n;
    cin>>n;
    vector<int> v(n);
    set<int> st;
    for(int i : v) {
        st.insert(i);
    }
    cout<<*--st.end();
}

// ------------------------------------------------------- Problem 2 ----------------------------------------------------------------------------------------------------------->
// Problem : Find the sum of all of its elements!
// Brute : Simply traverse & find the total sum

// Brute :
#include<iostream>
#include<vector>
using namespace std;

int main() {
    int n;
    cin>>n;
    vector<int> v(n);
    int sum = 0;
    for(int i = 0; i<n; i++) {
        cin>>arr[i];
        sum += arr[i];
    }
    cout<<sum;
}

// Alternative Brute :
#include<iostream>
#include<vector>
#include<map>
using namespace std;

int sumOfAll(vector<int> v) {
    map<int, int> mp;
    for(int i = 0; i < v.size(); i++) {
        mp[v[i]]++;
    }
    int sum = 0;
    for(auto i : mp) {
        sum += i.first * i.second;
    }
    return sum;
}

int main() {
    int n;
    cin>>n;
    vector<int> v(n);
    for(int i = 0; i < n; i++) cin>>v[i];
    cout<<sumOfAll(v);
}

// ------------------------------------------------------- Problem 3 ----------------------------------------------------------------------------------------------------------->
// Problem : Reverse an array
// Brute : Simply use two pointer and swap first and last element iteratively

void reverseArray(vector<int> &v) {
    if(v.empty() || v.size() == 1) return v;

    int s = 0; int e = v.size() - 1;
    while(s <= e) {
        swap(v[s++], v[e--]);
    }
}

int main() {
    int n;
    cin>>n;
    vector<int> v(n);
    for(int i = 0; i < n; i++) cin>>v[i];
    reverseArray(v);
    for(int i = 0; i < v.size(); i++) {
        cout<<v[i]<<" ";
    }
}

// ------------------------------------------------------- Problem 4 ----------------------------------------------------------------------------------------------------------->
// Problem : Reverse a array after a particular index!
// Brute Force : Provide a starting point for reversal simply.

#include<iostream>
#include<vector>
using namespace std;

vector<int> reverseAfterK(vector<int> &v, int k) {
    int start = k;
    int end = v.size() - 1;
    while(start <= end) {
        swap(v[start], v[end]);
        start++;
        end--;
    }
}

int main() {
    int n;
    cin>>n;
    vector<int> v(n);
    for(int i = 0; i < n; i++) {
        cin>>v[i];
    }
    int index;
    cin>>index;
    reverseAfterK(v, index);
    for(int i = 0; i < n; i++) {
        cout<<v[i]<<" ";
    }
}

// ------------------------------------------------------- Problem 5 ----------------------------------------------------------------------------------------------------------->
// Problem : Swap Alternatively in an Array
// Brute : Simply traverse towards the end of the array & swap adjacent elements skipping 1 each time.

void swapAlternate(vector<int> &v) {
    if(v.empty() || v.size() == 1) return v;

    for(int i = 0; i < v.size(); i = i + 2) {
        if(i + 1 < v.size()) {
            swap(v[i], v[i + 1]);
        }
    }
}

int main() {
    int n;
    cin>>n;
    vector<int> v(n);
    for(int i = 0; i < n; i++) cin>>v[i];
    swapAlternate(v);
    for(int i = 0; i < v.size(); i++) {
        cout<<v[i]<<" ";
    }
}

// ------------------------------------------------------- Problem 6 ----------------------------------------------------------------------------------------------------------->
// Problem : Second Largest Element
// Brute Force : Sort the array in ascending order and get the (n-2)th element
// Better : Traverse the array, and maintain two values largest and second largest at every iteration, and by the end of the array, you will get the second largest.

// Better :
#include<iostream>
#include<vector>
using namespace std;

int secondLargestElement(vector<int>& nums) {
    if(nums.empty() || nums.size() == 1) return -1;

    int maxi = INT_MIN;
    int secMaxi = INT_MIN;

    for(int i = 0; i < nums.size(); i++) {
        if(nums[i] > maxi) {
            secMaxi = maxi;
            maxi = nums[i];
        }
        else if(nums[i] < maxi && nums[i] >= secMaxi) {
            secMaxi = nums[i];
        }
    }
    return (secMaxi == INT_MIN) ? -1 : secMaxi;
}

int main() {
    int size;
    cin>>size;
    vector<int> v(size);
    for(int i =  0; i < size; i++) {
        cin>>v[i];
    }
    cout<<secondLargestElement(v);
}

// ------------------------------------------------------- Problem 7 ----------------------------------------------------------------------------------------------------------->
// Problem : Check if an Array is Sorted (Ascending)
// Brute Force : Keep comparing the next element to its previous element and if at any moment the next element is smaller than the previous element, then simply return false/unsorted.

// Brute Force
#include<iostream>
#include<vector>
using namespace std;

int main() {
    int size;
    cin>>size;
    vector<int> v(size);
    for(int i =  0; i < size; i++) {
        cin>>v[i];
    }

    for(int i = 0; i < size - 1; i++) {
        if(v[i] > v[i+1]) {
            cout<<"Unsorted Array!";
            return 0;
        }
    }
    cout<<"Sorted Array!";
    return 0;
}

// ------------------------------------------------------- Problem 8 ----------------------------------------------------------------------------------------------------------->
// Problem : Remove Duplicates in-place from Sorted Array
// Brute Force : (Not In Place) - Insert all the elemeents into a set and then insert back them into the original vector and decrease the size of the original vector to its new length.
// Better : As the is sorted, we can traverse using two pointers, one will take care of the last unique element and the other will traverse further over duplicates until a new unique element occurs & then will resize the vector accordingly.

#include<iostream>
#include<set>
using namespace std;

// Brute Force
void removeDuplicates1(vector<int> &v) {
    if(v.empty()) {
        cout<<"Array is empty!";
        return;
    }
    
    set<int> st(v.begin(), v.end());
    
    int i = 0;
    for(int val : st) {
        v[i++] = val;
    }
    
    v.resize(st.size);
}

// Better
void removeDuplicates2(vector<int> &v) {
    if(v.empty()) {
        cout<<"Array is empty!";
        return;
    }
    
    int i = 0; int j = i+1;
    while(j < v.size()) {
        if(v[i] != v[j]) {
            i++;
            v[i] = v[j];
        }
        j++;
    }
    
    v.resize(i+1);
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i =  0; i < size; i++) {
        cin>>v[i];
    }
    
    removeDuplicates1(v);
    // removeDuplicates2(v);
    
    for(int i = 0; i < size; i++) {
        cout<<v[i]<<" ";
    }
}

// ------------------------------------------------------- Problem 9 ----------------------------------------------------------------------------------------------------------->
// Problem : Left Rotate the Array by One
// Brute Force : Simply store the first value in a variable and shift the rest of the array by one towards left and update the last value with the stored value.
// Better : Conceptually divide the arrays into three sections, index0 - (k-1), k - indexN & index0 - indexN, and Reverse the three sections one by one.

// Brute Force
#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;

// Brute Force
void leftRotateByOneA(vector<int> &v) {
    if(v.empty()) {
        cout<<"Empty array!";
        return;
    }
    
    int val = v[0];
    for(int i = 0; i < v.size() - 1; i++) {
        v[i] = v[i+1];
    }
    
    v[v.size() - 1] = val;
}

// Better
void leftRotateByOneB(vector<int> &v, int k) {
    if(v.empty()) {
        cout<<"Empty array!";
        return;
    }
    
    reverse(v.begin(), v.begin() + k);
    reverse(v.begin() + k, v.end());
    reverse(v.begin(), v.end());
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i =  0; i < size; i++) {
        cin>>v[i];
    }
    
    int k;
    cin>>k;
    
    // leftRotateByOneA(v);
    leftRotateByOneB(v, k);
    
    for(int i = 0; i < size; i++) {
        cout<<v[i]<<" ";
    }
}

// ------------------------------------------------------- Problem 10 ----------------------------------------------------------------------------------------------------------->
// Problem : Rotate the array to right by K steps
// Brute Force : Pick one element from the last & store it. And shift rest all the elements to wards the right, and repeat it K times.
// Optimal : Use the reverse method from C++

// Brute Force :
#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;

void rotatebyK1(vector<int> &v, int steps) {
    steps = steps % v.size();
    reverse(v.begin(), v.end());
    reverse(v.begin(), v.begin() + steps);
    reverse(v.begin() + steps, v.end());
}

// Optimal :
void rotatebyK2(vector<int> &v, int steps) {
    int n = v.size();
    steps = steps % n;
    for(int i = 0; i < steps; i++) {
        int lastVal = v[n-1];
        for(int j = n - 1; j > 0; j--) {
            v[j] = v[j-1];
        }
        v[0] = lastVal;
    }
}

int main() {
    int n;
    cin>>n;
    int steps;
    cin>>steps;
    vector<int> v(n);
    for(int i = 0; i < v.size(); i++) {
        cin>>v[i];
    }
    rotatebyK2(v, steps);
    for(int i = 0; i < v.size(); i++) {
        cout<<v[i]<<" ";
    }
}

// ------------------------------------------------------- Problem 11 ----------------------------------------------------------------------------------------------------------->
// Problem : Move all Zeros to the end of the array (Mainting Relative Order)
// Brute Force : Input all values to temporary array & then append number of zeroes as present in the original array.
// Better : (Order not maintained) Use two pointers, keep one at starting & another at the end, and swap based on zero and non zero conditions.
// Optimal : Use the read & write pointer strategy, as similar as removing duplicates problem, where one pointer will keep the track of the last non zero value & read pointer will track the next zero values and will swap/assign.

#include<iostream>
#include<vector>
using namespace std;

// Better
void moveZeroesToEnd(vector<int> &v) {
    if(v.empty()) {
        cout<<"Empty array!";
        return;
    }
    
    int i = 0; int j = v.size() - 1;
    while(i < j) {
        if(v[i] == 0 && v[j] == 0) j--;
        else if(v[i] != 0 && v[j] == 0) j--;
        else if(v[i] != 0 && v[j] != 0) i++;
        else {
            swap(v[i], v[j]);
            i++; j--;
        }
    }
}

// Optimal
void moveZeroesToEnd(vector<int> &v) {
    if(v.empty()) {
        cout<<"Empty array!";
        return;
    }
    
    int i = 0; int j = 0;
    while(j < v.size()) {
        if(v[j] != 0) {
            swap(v[i], v[j]);
            i++;
        }
        j++;
    }
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i =  0; i < size; i++) {
        cin>>v[i];
    }
    
    moveZeroesToEnd(v);
    
    for(int i = 0; i < size; i++) {
        cout<<v[i]<<" ";
    }
}

// ------------------------------------------------------- Problem 12 ----------------------------------------------------------------------------------------------------------->
// Problem : Linear Search
// Brute Force : Traverse the array linear way and compare it with the key at every iteration and if matches, return true or that element as per the need.

// Brute Force
#include<iostream>
#include<vector>
using namespace std;

bool linearSearch(vector<int> &v, int key) {
    if(v.empty()) return false;
    
    for(int i = 0; i < v.size(); i++) {
        if(v[i] == key) return true;
    }
    return false;
}

bool linearSearch2(vector<int> v, int key) {
    set<int> st;
    for(int i = 0; i < v.size(); i++) {
        st.insert(v[i]);
    }
    return st.count(key);
}

int linearSearch3(vector<int> v, int key) {
    map<int, int> mp;
    for(int i = 0; i < v.size(); i++) {
        if(!mp.count(v[i])) {
            mp[v[i]] = i;
        }
    }
    if(!mp.count(key)) return -1;
    return mp[key];
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i =  0; i < size; i++) {
        cin>>v[i];
    }
    
    int key;
    cin>>key;
    cout<<linearSearch(v, key);
}

// ------------------------------------------------------- Problem 13 ----------------------------------------------------------------------------------------------------------->
// Problem : Union of Two Sorted Arrays
// Brute Force 1 : This problem is based on set union, and as the arrays can contain duplicates, we can simply use hashmaps, so store all values from both the arrays and then simply iterate over the map to restore the values in final result array.
// Brute Force 2 : Similarly, we can use set, as we do not want duplicates in the final result, we can simply insert both the arrays into the set, and then insert back those set elements into the final result vector.
// Optimal : We can use two pointer strategy, where we can simply traverse both the arrays, and will keep on adding those values into the final result array.

#include<iostream>
#include<vector>
#include<map>
#include<set>
using namespace std;

// Brute Force 1 :
vector<int> unionOfTwoArrays1(vector<int> &v1, vector<int> &v2) {
    if(v1.empty()) return v2;
    if(v2.empty()) return v1;
    
    map<int, int> freqMap;
    for(int i : v1) freqMap[i]++;
    for(int i : v2) freqMap[i]++;
    
    vector<int> result;
    for(auto it : freqMap) {
        result.push_back(it.first);
    }
    
    return result;
}

// Brute Force 2 :
vector<int> unionOfTwoArrays2(vector<int> &v1, vector<int> &v2) {
    if(v1.empty()) return v2;
    if(v2.empty()) return v1;

    set<int> st;
    for(int i : v1) st.insert(i);
    for(int i : v2) st.insert(i);
    
    vector<int> result;
    for(int i : st) {
        result.push_back(i);
    }

    return result;
}

// Optimal :
vector<int> unionOfTwoArrays3(vector<int> &v1, vector<int> &v2) {
    if(v1.empty()) return v2;
    if(v2.empty()) return v1;

    int i = 0; int j = 0;
    vector<int> result;

    while(i < v1.size() && j < v2.size()) {
        if(v1[i] < v2[j]) {
            if(result.empty() || result.back() != v1[i]) {
                result.push_back(v1[i]);
            }
            i++;
        }
        else if(v1[i] > v2[j]) {
            if(result.empty() || result.back() != v2[j]) {
                result.push_back(v2[j]);
            }
            j++;
        }
        else {
            if(result.empty() || result.back() != v1[i]) {
                result.push_back(v1[i]);
            }
            i++; j++;
        }
    }
    
    while(i < v1.size()) {
        if(result.empty() || result.back() != v1[i]) {
            result.push_back(v1[i]);
            }
            i++;
        }
        
        while(j < v2.size()) {
            if(result.empty() || result.back() != v2[j]) {
                result.push_back(v2[j]);
        }
        j++;
    }
    
    return result;
}

int main() {
    int size1, size2;
    cin>>size1>>size2;
    
    vector<int> v1(size1);
    for(int i =  0; i < size1; i++) {
        cin>>v1[i];
    }
    
    vector<int> v2(size2);
    for(int i =  0; i < size2; i++) {
        cin>>v2[i];
    }

    vector<int> result = unionOfTwoArrays1(v1, v2);
    for(int i = 0; i < result.size(); i++) {
        cout<<result[i]<<" ";
    }
}

// ------------------------------------------------------- Problem 14 ----------------------------------------------------------------------------------------------------------->
// Problem : Find the Missing Number
// Brute Force : Simple linear traversal and finding the missing element between [1,N] in the array.
// Better : Find the sum of all the numbers from 1-n & sum of all the numbers in the array and their subtraction will be the missing number.
// Optimal : Use the XOR Operation.

#include<iostream>
#include<vector>
using namespace std;

// Better
int findMissingNumber1(vector<int> v) {
    if(v.empty()) return -1;
    
    int range = v.size() + 1;
    long long sum1 = 1LL * range * (range + 1) / 2; // 1LL for just in case of large sums
    long long sum2 = 0;

    for(int i = 0; i < v.size(); i++) {
        sum2 += v[i];
    }
    
    return sum1 - sum2;
}

// Optimal
int findMissingNumber2(vector<int> v) {
    if(v.empty()) return -1;
    
    int range = v.size() + 1;
    int XorVal = 0;
    for(int i = 1; i <= range; i++) {
        XorVal ^= i;
    }

    for(int i = 0; i < v.size(); i++) {
        XorVal ^= v[i];
    }
    
    return XorVal;
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i =  0; i < size; i++) {
        cin>>v[i];
    }
    
    cout<<findMissingNumber2(v);
}

// ------------------------------------------------------- Problem 15 ----------------------------------------------------------------------------------------------------------->
// Problem : Count Maximum Consecutive One's in the array
// Brute / Optimal : Traverse by keeping the track of maximum consecutive ones everytime the streak breaks. and return the final maximum ones value.

#include<iostream>
#include<vector>
using namespace std;

int maxConsecutiveOnes(vector<int> &v) {
    if(v.empty()) return -1;

    int maxOnesCount = 0;
    int currentCount = 0;
    
    for(int i = 0; i < v.size(); i++) {
        if(v[i] == 1) {
            currentCount++;
        }
        else {
            currentCount = 0;
        }
        maxOnesCount = max(currentCount, maxOnesCount);
    }

    return maxOnesCount;
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i =  0; i < size; i++) {
        cin>>v[i];
    }
}

// ------------------------------------------------------- Problem 16 ----------------------------------------------------------------------------------------------------------->
// Problem : Find the number that appears once, and the other numbers twice
// Brute Force : Pick each element one by one and traverse the same array and count occurrence, and check for the count everytime the inner loop ends, if the count == 1, then return the number simply.
// Better : Use a map to count frequency of each number, and then get the number with the frequency one. And this same can be done using another array (but that will waste a lots of space unneccessarily).
// Optimal : We can use the properties, if the other numbers are appearing twice, we can simply XOR all the numbers in the array and only one number will remain at the end, that will be the unique number.

#include<iostream>
#include<vector>
using namespace std;

// Optimal :
int getSingleElement(vector<int> &v) {
    if(v.empty()) return -1;
    
    int XorVal = 0;
    for(int i = 0; i < v.size(); i++) {
        XorVal ^= v[i];
    }
    
    return XorVal;
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i =  0; i < size; i++) {
        cin>>v[i];
    }

    cout<<getSingleElement(v);
}

// ------------------------------------------------------- Problem 17 ----------------------------------------------------------------------------------------------------------->
// Problem : Check whether an array contains any unique element or not!
// Brute Force : Simple traverse the array & store its frequency using another array. And re-traverse that freq array to find any value 1 at any index, if present then true otherwise false.
// Better : Same approach as brute force, just use HashMap

#include<iostream>
#include<vector>
#include<map>
using namespace std;

bool containsUniqueElement(vector<int> &v) {
    if(v.empty()) return false;
    if(v.size() == 1) return true;

    map<int, int> hash;
    for(int i : v) hash[i]++;

    for(auto it : hash) {
        if(it.second == 1) return true;
    }
    return false;
}

int main() {
    int size;
    cin>>size;
    vector<int> v(size);
    for(int i =  0; i < size; i++) {
        cin>>v[i];
    }
    cout<<containsUniqueElement(v);
}

// ------------------------------------------------------- Problem 18 ----------------------------------------------------------------------------------------------------------->
// Problem : Check whether an array contains 1 unique element or not, and print that unique element! or contains any odd duplicates (focus on 1 unique element)
//         : Contraint : The array will have only one unique element or only pair of odd duplicates
// Brute Force : Simply traverse the array and count the occurences of all numbers and store in another array. And re traverse this array. And get the number of indexes where value is 1 or odd. And return the element.
// Better : Follow the above approach only, just use HashMaps.
// Optimal : Simply use XOR Operations over the array. And final answer will be the result of the XOR Operations.

int findUniqueElement(vector<int> &v) {
    if(v.empty()) return false;
    if(v.size() == 1) return true;

    int xorVal = 0;
    for(int i = 0; i < v.size(); i++) {
        xorVal ^= v[i];
    }
    return xorVal;
}

int main() {
    int size;
    cin>>size;
    vector<int> v(size);
    for(int i =  0; i < size; i++) {
        cin>>v[i];
    }
    cout<<findUniqueElement(v);
}

// ------------------------------------------------------- Problem 19 ----------------------------------------------------------------------------------------------------------->
// Problem : Find intersection of two arrays!
//         : Here we need to first consider some cases like : Case 1 : Both arrays are unsorted
//                                                          : Case 2 : Both arrays are sorted
//                                                          : Case 3 : One array is unsorted, the other is sorted — unsorted is the main reference
//                                                          : Case 4 : One array is unsorted, the other is sorted — sorted is the main reference
// Brute Force (All Cases) : Simply traverse using a nested loop & add the common elements into the final vector array & mark the already added elements visited/INT_MIN.
// Better Brute Force (Case 2 & 3) : Add some additional checks in the above brute force, like if the while traversing the sorted array, nested inside the unsorted array, if the sorted array element goes > unsorted arrat element simply break.
// Optimal 1 (Case 2) : Use two pointers & traverse both the array and keep adding them into the final result vector
// Optimal 2 (All Cases) : Use HashMap & traverse the first array & store freq of each element. Then traverse the second array & if the element of the second array exists in the map, then add that element in the array & reduuce the count by 1.
// Optimal 3 (All Cases) : If duplicates are not required in the final result, simply use ordered set, and store all the elements in the set from both the arrays & then create the final vector using this set.

// Brute Force (All Cases)
#include<iostream>
#include<vector>
#include<set>
#include<unordered_map>
using namespace std;

vector<int> intersectionOfArrays1(vector<int> v1, vector<int> v2) {
    vector<int> ans;
    for(int i = 0; i<v1.size(); i++) {
        for(int j = 0; j<v2.size(); j++) {
            if(v1[i] == v2[j]) {
                ans.push_back(v1[i]);
                v2[j] = INT_MIN;
                break;
            }
        }
    }
    return ans;
}

// Better Brute Force (Case 2 & 3) :
vector<int> intersectionOfArrays2(vector<int> v1, vector<int> v2) {
    sort(v2.begin(), v2.end());
    vector<int> intersect;
    for(int i = 0; i < v1.size(); i++) {
        int j = 0;
        while(j < v2.size()) {
            if(v1[i] == v2[j]) {
                intersect.push_back(v2[j]);
                v2[j] = INT_MIN;
                break;
            }
            else if(v1[i] > v2[j]) {
                j++;
            }
            else {
                break;
            }
        }
    }
    return intersect;
}

// Optimal 1 (Case 2) :
vector<int> intersectionOfArrays3(vector<int> v1, vector<int> v2) {
    sort(v2.begin(), v2.end());
    sort(v1.begin(), v1.end());
    
    vector<int> intersect;
    bool commonPresent = false;

    int i = 0; int j = 0;
    while(i < v1.size() && j < v2.size()) {
        if(v1[i] == v2[j]) {
            commonPresent = true;
            intersect.push_back(v2[j]);
            i++; j++;
        }
        else if(v1[i] > v2[j]) {
            j++;
        }
        else {
            i++;
        }
    }
    if(commonPresent) {
        return intersect;
    }
    else {
        intersect.push_back(-1);
        return intersect;
    }
}

// Optimal 2 (All Cases) :
vector<int> intersectionOfArrays4(vector<int> v1, vector<int> v2) {
    vector<int> ans;
    map<int, int> count;
    for(int i = 0; i<v1.size(); i++) {
        count[v1[i]]++;
    }
    for(int i = 0; i<v2.size(); i++) {
        if(count[v2[i]] > 0) {
            ans.push_back(v2[i]);
            count[v2[i]]--;
        }
    }
    return ans;
}

// Optimal 3 (All Cases) :
vector<int> intersectionOfArrays5(vector<int> v1, vector<int> v2) {
    set<int> setV1(v1.begin(), v1.end());
    vector<int> ans;
    bool commonPresent = false;
    for(int x : v2) {
        if(setV1.count(x)) {
            ans.push_back(x);
            commonPresent = true;
            setV1.erase(x);
        }
    }
    if(commonPresent) {
        return ans;
    }
    else {
        ans.push_back(-1);
        return ans;
    }
}

int main() {
    int n1, n2;
    cin>>n1>>n2;
    vector<int> v1(n1);
    vector<int> v2(n2);
    for(int i = 0; i<n1; i++) {
        cin>>v1[i];
    }
    for(int i = 0; i<n2; i++) {
        cin>>v2[i];
    }
    if(v1.size() <= v2.size()) {
        vector<int> ans = intersectionOfArrays5(v1, v2);
        for(int i = 0; i < ans.size(); i++) {
            cout<<ans[i]<<" ";
        }
    }
    else {
        vector<int> ans = intersectionOfArrays5(v2, v1);
        for(int i = 0; i < ans.size(); i++) {
            cout<<ans[i]<<" ";
        }
    }
}

// ------------------------------------------------------- Problem 20 ----------------------------------------------------------------------------------------------------------->
// Problem : Find all pairs of elements in an array such that the sum of each pair equals a given value S. The pairs should satisfy the following conditions :
//         : 1) Each pair should be sorted in ascending order.
//         : 2) The list of pairs should be sorted primarily by the first value of the pairs, and if two pairs have the same first value, they should be sorted by the second value.
//         : 3) Each unique valid pair should appear only once, even if duplicates exist in the array. For example, if S = 4 and the array is {2, 2}, the output should include the pair {2, 2} only once.
// Brute Force : Check every possible pair using two loops, sort each matching pair, and manually sort the final list later—which keeps all duplicate pairs.
// Better : Check every possible pair using two loops, but throw matching pairs directly into a std::set to automatically eliminate duplicates and handle sorting.
// Optimal : Scan the array using a frequency map to look up complements instantly in \(\mathcal{O}(1)\) time, safely validating pairs like {2, 2} before saving the unique results into a set.

// Brute Force :
#include<iostream>
#include<vector>
#include<set>
#include<map>
#include<algorithm>
using namespace std;

vector<vector<int>> findPairSum(vector<int> v, int sum) {
    vector<vector<int>> valPair;
    for(int i = 0; i < v.size(); i++) {
        for(int j = i + 1; j < v.size(); j++) {
            if(v[i] + v[j] == sum) {
                vector<int> valSum;
                valSum.push_back(min(v[i], v[j]));
                valSum.push_back(max(v[i], v[j]));
                valPair.push_back(valSum);
            }
        }
    }
    sort(valPair.begin(), valPair.end());
    valPair.erase(unique(valPair.begin(), valPair.end()), valPair.end());
    if (valPair.empty()) {
        return {{-1}};
    }
    return valPair;
}

// Better :
vector<vector<int>> findPairSum2(vector<int> v, int sum) {
    set<pair<int,int>> valPair;
    for(int i = 0; i < v.size(); i++) {
        for(int j = i + 1; j < v.size(); j++) {
            if(v[i] + v[j] == sum) {
                valPair.insert({min(v[i], v[j]), max(v[i], v[j])});
            }
        }
    }
    vector<vector<int>> result;
    for(auto &p : valPair) {
        result.push_back({p.first, p.second});
    }
    return result;
}

// Optimal :
vector<vector<int>> findPairSum3(vector<int> v, int sum) {
    map<int, int> freq;
    set<pair<int, int>> valPair;

    for (int num : v) {
        freq[num]++;
    }

    for (int i = 0; i < v.size(); i++) {
        int complement = sum - v[i];

        // Case 1: Pair of same elements (like 2 + 2 = 4)
        if (v[i] == complement && freq[v[i]] >= 2) {
            valPair.insert({v[i], v[i]});
            freq[v[i]] = 0; // mark both used
        }

        // Case 2: Normal case with two different values
        else if (v[i] != complement && freq[v[i]] > 0 && freq[complement] > 0) { // You may remove : v[i] != complement
            valPair.insert({min(v[i], complement), max(v[i], complement)});
            freq[v[i]] = 0;
            freq[complement] = 0;
        }
    }

    vector<vector<int>> result;
    for (auto &i : valPair) {
        result.push_back({i.first, i.second});
    }

    return result.size() > 0 ? result : vector<vector<int>>{{-1}};
}

int main() {
    int n;
    cin>>n;
    vector<int> v(n);
    for(int i = 0; i<n; i++) {
        cin>>v[i];
    }
    int sum;
    cin>>sum;
    vector<vector<int>> ans = findPairSum2(v, sum);
    if (ans.size() == 1 && ans[0].size() == 1 && ans[0][0] == -1) {
        cout << "[-1]";
    }
    else {
        cout << "[";
        for (int i = 0; i < ans.size(); i++) {
            cout << "[";
            for (int j = 0; j < ans[i].size(); j++) {
                cout << ans[i][j];
                if (j != ans[i].size() - 1) cout << ", ";
            }
            cout << "]";
            if (i != ans.size() - 1) cout << ", ";
        }
        cout << "]";
    }
}

// ------------------------------------------------------- Problem 21 ----------------------------------------------------------------------------------------------------------->
// Problem : Merge 2 sorted arrays!
//         : Different Scenarios : Input States : Both arrays unsorted, one sorted + one unsorted, or both arrays already sorted.
//                               : Duplicate Handling : Allowing duplicate values or filtering them out so the output contains only unique elements.
//                               : Output Ordering : Needing the final merged array to be in a sorted ascending order versus keeping the natural insertion order (unsorted).
// Brute Force : Merge both the arrays and use some efficient sorting algorithm like Quick sort
// Brute Force 2 : Copies the first array and appends the second array directly to the end without sorting.
// Optimal (Sorted Inputs) : Uses two pointers to traverse both pre-sorted arrays simultaneously, picking the smaller element at each step to build a sorted result in a single pass.
// Optimal (Unique Input & Output) : Inserts elements from both arrays into a hash set, which automatically strips out duplicates, then converts the set back into a vector.

// Brute Force :
#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;

vector<int> mergeTheTwo(vector<int> v1, vector<int> v2) {
    if(v1.size() == 0) {
        sort(v2.begin(), v2.end());
        return v2;
    }
    if(v2.size() == 0){
        sort(v1.begin(), v1.end());
        return v1;
    }

    vector<int> result;
    for(int val : v1) result.push_back(val);
    for(int val : v2) result.push_back(val);

    // OR DO THIS

    // vector<int> result = v1;
    // result.insert(result.end(), v2.begin(), v2.end());
    
    sort(result.begin(), result.end()); // Used here as it implements quick-sort! and takes less time! Otherwise you can use normal sorting algorithms like insertion, bubble and selection!
    return result;
}

// Brute Force 2 :
vector<int> mergeTheTwo2(vector<int> v1, vector<int> v2) {
    if(v1.size() == 0) return v2;
    if(v2.size() == 0) return v1;

    vector<int> ans = v1;
    ans.insert(ans.end(), v2.begin(), v2.end());

    // or simply
    // v1.insert(v1.end(), v2.begin(), v2.end());
    return ans;
}

// Optimal (Sorted Inputs) :
vector<int> mergeTheTwo3(vector<int> v1, vector<int> v2) {
    vector<int> ans;
    int i = 0;
    int j = 0;
    while(i < v1.size() && j < v2.size()) {
        if(v1[i] <= v2[j]) {
            ans.push_back(v1[i]);
            i++;
        }
        else {
            ans.push_back(v2[j]);
            j++;
        }
    }
    while(i < v1.size()) {
        ans.push_back(v1[i]);
        i++;
    }
    while(j < v2.size()) {
        ans.push_back(v2[i]);
        j++;
    }
    return ans;
}

// Optimal (Unique Input & Output) :
vector<int> mergeTheTwo4(vector<int> v1, vector<int> v2) {
    unordered_set<int> ans;
    for(int val : v1) ans.insert(val); 
    for(int val : v2) ans.insert(val); 
    return vector<int>(ans.begin(), ans.end());
}

int main() {
    int n1, n2;
    cin>>n1>>n2;
    vector<int> v1(n1);
    for(int i = 0; i < n1; i++) {
        cin>>v1[i];
    }
    vector<int> v2(n2);
    for(int i = 0; i < n2; i++) {
        cin>>v2[i];
    }
    vector<int> ans = mergeTheTwo4(v1, v2);
    for(int i = 0; i < ans.size(); i++) {
        cout<<ans[i]<<" ";
    }
}

// ------------------------------------------------------- Problem 22 ----------------------------------------------------------------------------------------------------------->
// Problem : Check if an array is sorted and rotated or not!
// Brute Force : Find the single drop point where arr[i] > arr[i+1], verify that both segments are sorted, and check that the last element is less than the first.
// Optimal : Count total drop points where arr[i] > arr[i+1], including the wrap-around comparison between the last and first elements, and ensure there is at most one break.

// Brute Force :
#include<iostream>
#include<vector>
using namespace std;

bool sortedRotated1(vector<int> v) {
    int n = v.size();
    int pivot = -1;
    for(int i = 0; i < n - 1; i++) {
        if(v[i] > v[i + 1]) {
            pivot = i + 1;
            break;
        }
    }
    
    if(pivot == -1) {
        cout<<"Sorted but not rotated!";
        return false;
    }

    for(int i = 0; i < pivot - 1; i++) {
        if(v[i] > v[i + 1]) {
            return false;
        }
    }

    for(int i = pivot; i < n - 1; i++) {
        if(v[i] > v[i + 1]) {
            return false;
        }
    }
    
    if(v[0] < v[n - 1]) return false;
    return true;
}

// Optimal :
bool sortedRotated2(vector<int> v) {
    int n = v.size();
    int countBreaks = 0;
    for(int i = 0; i < n; i++) {
        if(v[i] > v[(i + 1) % n]) {
            countBreaks++;
        }
    }
    return countBreaks == 1;
}

int main() {
    int n;
    cin>>n;
    vector<int> v(n);
    for(int i = 0; i < n; i++) {
        cin>>v[i];
    }
    (sortedRotated1(v) == true) ? cout<<"True"<<endl : cout<<"False"<<endl;
}

// ------------------------------------------------------- Problem 23 ----------------------------------------------------------------------------------------------------------->
// Problem : Addition of two arrays
// Brute Force 1 : Iterate right-to-left with two pointers to add corresponding digits along with a running carry, constructing the final value using a base-10 position multiplier.
// Brute Force 2 : Iterate right-to-left adding corresponding digits and a carry, append each sum % 10 to a result vector, and reverse the vector at the end to restore the proper order.

// Brute Force 1 :
#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;

long long additionOfArrays(vector<int> v1, vector<int> v2) {
    int carry = 0;
    int sum = 0;
    int i = v1.size() - 1;
    int j = v2.size() - 1;
    int digit = -1;
    long ans = 0;
    long multiplier = 1;
    while(i >= 0 && j >= 0) {
        sum = v1[i] + v2[j] + carry;
        carry = sum/10;
        digit = sum%10;
        ans = (multiplier * digit) + ans;
        multiplier *= 10;
        i--; j--;
    }
    while(i >= 0) {
        sum = v1[i] + carry;
        carry = sum/10;
        digit = sum%10;
        ans = (multiplier * digit) + ans;
        multiplier *= 10;
        i--;
    }
    while(j >= 0) {
        sum = v2[j] + carry;
        carry = sum/10;
        digit = sum%10;
        ans = (multiplier * digit) + ans;
        multiplier *= 10;
        j--;
    }
    while(carry != 0) {
        ans = (multiplier * carry) + ans;
        multiplier *= 10;
        carry = carry/10;
    }
    return ans;
}

// Brute Force 2 :
vector<int> additionOfArrays(vector<int> v1, vector<int> v2) {
    int carry = 0;
    int sum = 0;
    int i = v1.size() - 1;
    int j = v2.size() - 1;
    vector<int> result;
    while(i >= 0 && j >= 0) {
        sum = v1[i] + v2[j] + carry;
        carry = sum/10;
        sum = sum%10;
        result.push_back(sum);
        i--; j--;
    }
    while(i >= 0) {
        sum = v1[i] + carry;
        carry = sum/10;
        sum = sum%10;
        result.push_back(sum);
        i--;
    }
    while(j >= 0) {
        sum = v2[j] + carry;
        carry = sum/10;
        sum = sum%10;
        result.push_back(sum);
        j--;
    }
    while(carry != 0) {
        result.push_back(carry);
        carry = carry/10;
    }
    reverse(result.begin(), result.end());
    return result;
}

int main() {
    int n1, n2;
    cin>>n1>>n2;
    vector<int> v1(n1);
    for(int i = 0; i < n1; i++) {
        cin>>v1[i];
    }
    vector<int> v2(n2);
    for(int i = 0; i < n2; i++) {
        cin>>v2[i];
    }
    vector<int> ans = additionOfArrays(v1, v2);
    for(int val : ans) cout<<val;
}

// ------------------------------------------------------- Problem 24 ----------------------------------------------------------------------------------------------------------->
// Problem : Sort 0, 1
// Brute Force : Use some sorting algorithm, like quick sort
// Better : Count all the zeroes & ones, and write them again into the same array first all zeroes and then all ones.
// Optimal : Simply traverse the array using two pointers. And keep swapping 0s & 1s.

// Optimal :
#include<iostream>
#include<vector>
using namespace std;

void sort01(vector<int> &v) {
    int start = 0; int end = v.size() - 1;
    while(start < end) {
        while(v[start] == 0 && start < end) {
            start++;
        }
        while(v[end] == 1 && start < end) {
            end--;
        }
        if(start < end) {
            swap(v[start], v[end]);
            start++; end--;
        }
    }
}

int main() {
    int size;
    cin>>size;
    vector<int> v(size);
    for(int i = 0; i < size; i++) {
        cin>>v[i];
    }
    sort01(v);
}

// ------------------------------------------------------- Problem 25 ----------------------------------------------------------------------------------------------------------->
// Problem : Longest Subarray with given Sum K (Only Positives)
// Brute Force : Traverse the array with two pointers, which will denote the window size. Keep adding values until the sum == K, if it get equals K, note the size of the subarray and break when size > K.
// Better : Use two pointers to maintain, expand, and shrink the window size as per the sum value, and when sum == k, stores the maxLen and if sum > k then shrinks the window.
// Optimal 1 : We don't need to shrink continously below the maxLen, so we replaced the "while" with "if"
// Optimal 2 : Prefix Sum & Hashmap (Can be used here, but works best in case of +ve, -ve & zeroes.)

#include<iostream>
#include<vector>
using namespace std;

// Brute Force : 
int longestSubarrayLen1(vector<int> &v, int k) {
    if(v.empty()) return 0;
    
    int maxLen = 0;
    int sum = 0;
    
    for(int i = 0; i < v.size(); i++) {
        sum = 0;
        for(int j = i; j < v.size(); j++) {
            sum += v[j];
            if(sum == k) {
                maxLen = max(maxLen, j - i + 1);
            }
            else if(sum > k) {
                break;
            }
        }
    }
    return maxLen;
}

// Better :
int longestSubarrayLen2(vector<int> &v, int k) {
    if(v.empty()) return 0;
    
    int left = 0;
    int right = 0;
    int sum = 0;
    int maxLen = 0;
    
    while(right < v.size()) {
        sum += v[right];
        while(left <= right && sum > k) {
            sum -= v[left];
            left++;
        }
        if(sum == k) {
            maxLen = max(maxLen, right - left + 1);
        }
        right++;
    }
    return maxLen;
}

// Optimal 1 :
int longestSubarrayLen2(vector<int> &v, int k) {
    if(v.empty()) return 0;
    
    int left = 0;
    int right = 0;
    int sum = 0;
    int maxLen = 0;
    
    while(right < v.size()) {
        sum += v[right];
        if(left <= right && sum > k) {
            sum -= v[left];
            left++;
        }
        if(sum == k) {
            maxLen = max(maxLen, right - left + 1);
        }
        right++;
    }
    return maxLen;
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i = 0; i < size; i++) {
        cin>>v[i];
    }
    
    int k;
    cin>>k;

    int finalLength = longestSubarrayLen(v, k);
    cout<<finalLength<<endl;
}

// ------------------------------------------------------- Problem 26 ----------------------------------------------------------------------------------------------------------->
// Problem : Longest Subarray with given Sum K (Positives & Negatives)