// ------------------------------------------------ Binary Search -------------------------------------------------------------->
// ------------------------------------------------ Problem 1 -------------------------------------------------------------->
// Problem : Finding a key in an array!
// Brute Force : Linear Search
// Better : Binary Search

#include<iostream>
#include<vector>
using namespace std;

int findKey(vector<int> &v, int key) {
    if(v.empty()) return -1;

    int s = 0;
    int e = v.size() - 1;
    int mid = s + (e-s)/2;
    
    while(s <= e) {
        if(v[mid] == key) {
            return mid;
        }
        else if(v[mid] > key) e = mid - 1;
        else s = mid + 1;
        mid = s + (e-s)/2;
    }
    return -1;
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i = 0; i < size; i++) {
        cin>>v[i];
    }
    
    int key;
    cin>>key;
    
    cout<<findKey(v)<<endl;
}

// ------------------------------------------------ Problem 2 -------------------------------------------------------------->
// Problem : Given a sorted array of nums and an integer x, write a program to find the lower bound of x.
//         : The lower bound algorithm finds the first and smallest index in a sorted array where the value at that index is greater than or equal to a given key i.e. x.
//         : If no such index is found, return the size of the array.

#include<iostream>
#include<vector>
using namespace std;

int lowerBound(vecctor<int> &v, int value) {
    if(v.empty()) return -1;

    int s = 0; int e = v.size() - 1;
    int mid = s + (e-s)/2;

    int candidate = -1;
    while(s <= e) {
        if(v[mid] >= value) {
            candidate = mid;
            e = mid - 1;
        }
        else {
            s = mid + 1;
        }
        mid = s + (e-s)/2;
    }
    return (candidate == -1) ? v.size() : candidate;
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i = 0; i < size; i++) {
        cin>>v[i];
    }
    int value;
    cin>>value;
    cout<<lowerBound(v)<<endl;
}

// ------------------------------------------------ Problem 3 -------------------------------------------------------------->
// Problem : Given a sorted array of nums and an integer x, write a program to find the upper bound of x.
//         : The upper bound of x is defined as the smallest index i such that nums[i] > x.
//         : If no such index is found, return the size of the array.

#include<iostream>
#include<vector>
using namespace std;

int upperBound(vecctor<int> &v, int value) {
    if(v.empty()) return -1;
    
    int s = 0; int e = v.size() - 1;
    int mid = s + (e-s)/2;

    int candidate = -1;
    while(s <= e) {
        if(v[mid] > value) {
            candidate = mid;
            e = mid - 1;
        }
        else {
            s = mid + 1;
        }
        mid = s + (e-s)/2;
    }
    return (candidate == -1) ? v.size() : candidate;
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i = 0; i < size; i++) {
        cin>>v[i];
    }
    int value;
    cin>>value;
    cout<<upperBound(v)<<endl;
}

// ------------------------------------------------ Problem 4 -------------------------------------------------------------->
// Problem : Given a sorted array of nums consisting of distinct integers and a target value, return the index if the target is found. If not, return the index where it would be if it were inserted in order.
// Solution : Find the lower bound

#include<iostream>
#include<vector>
using namespace std;

int searchInsertPosition(vector<int> &v, int value) {
    if(v.empty()) return -1;

    int s = 0; int e = v.size() - 1;
    int mid = s + (e-s)/2;

    int candidate = -1;
    while(s <= e) {
        if(v[mid] >= value) {
            candidate = mid;
            e = mid - 1;
        }
        else {
            s = mid + 1;
        }
        mid = s + (e-s)/2;
    }
    return (candidate == -1) ? v.size() : candidate;
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i = 0; i < size; i++) {
        cin>>v[i];
    }
    int value;
    cin>>value;
    cout<<searchInsertPosition(v)<<endl;
}

// ------------------------------------------------ Problem 5 -------------------------------------------------------------->
// Problem : Given a sorted array nums and an integer x. Find the floor and ceil of x in nums. The floor of x is the largest element in the array which is smaller than or equal to x. The ceiling of x is the smallest element in the array greater than or equal to x. If no floor or ceil exists, output -1.
// Solution : Binary search with little manipulation with the lower & upper bound logic

#include<iostream>
#include<vector>
using namespace std;

vector<int> getFloorAndCeil(vector<int> nums, int value) {
    if(nums.empty()) return {};
    
    int floorCandidate = -1;
    int ceilCandidate = -1;

    int s = 0; int e = nums.size() - 1;
    int mid = s + (e-s)/2;
    
    while(s <= e) {
        if(nums[mid] <= value) {
            floorCandidate = nums[mid];
            s = mid + 1;
        }
        if(nums[mid] >= value) {
            ceilCandidate = nums[mid];
            e = mid - 1;
        }
        mid = s + (e-s)/2;
    }
    
    vector<int> result;
    result.push_back(floorCandidate);
    result.push_back(ceilCandidate);
    return result;
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i = 0; i < size; i++) {
        cin>>v[i];
    }
    int value;
    cin>>value;
    vector<int> result = getFloorAndCeil(v, value);
    for(int i = 0; i < result.size(); i++) {
        cout<<result[i]<<" ";
    }
}

// ------------------------------------------------ Problem 6 -------------------------------------------------------------->
// Problem : Given an array of integers nums sorted in non-decreasing order, find the starting and ending position of a given target value. If the target is not found in the array, return [-1, -1].
// Solution : Find the first and last occurences separetely within one function itself

#include<iostream>
#include<vector>
using namespace std;

vector<int> searchRange(vector<int> &nums, int value) {
    if(nums.empty()) return {-1, -1};

    int firstOcc = -1;
    int lastOcc = -1;
    
    // First Occurence
    int s = 0; int e = nums.size() - 1;
    while(s <= e) {
        int mid = s + (e-s)/2;
        if(nums[mid] == value) {
            firstOcc = mid;
            e = mid - 1;
        }
        else if(nums[mid] < value) {
            s = mid + 1;
        }
        else {
            e = mid - 1;
        }
    }

    // Last Occurence
    s = 0; e = nums.size() - 1;
    while(s <= e) {
        int mid = s + (e-s)/2;
        if(nums[mid] == value) {
            lastOcc = mid;
            s = mid + 1;
        }
        else if(nums[mid] < value) {
            s = mid + 1;
        }
        else {
            e = mid - 1;
        }
    }
    
    vector<int> result;
    result.push_back(firstOcc);
    result.push_back(lastOcc);
    return result;
}

int main() {
    int size;
    cin>>size;
    
    vector<int> v(size);
    for(int i = 0; i < size; i++) {
        cin>>v[i];
    }
    int value;
    cin>>value;
    vector<int> result = searchRange(v, value);
    for(int i = 0; i < result.size(); i++) {
        cout<<result[i]<<" ";
    }
}

// ------------------------------------------------ Problem 7 -------------------------------------------------------------->
