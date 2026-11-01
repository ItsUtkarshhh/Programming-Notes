#include<iostream>
#include<vector>
using namespace std;

void insertionSort(vector<int> &v) {
    if(v.empty() || v.size() == 1) {
        return;
    }

    for(int i = 1; i < v.size(); i++) {
        int currentValue = v[i];
        int j = i - 1;
        while(j >= 0 && v[j] > currentValue) {
            if(v[j] > currentValue) {
                v[j + 1] = v[j];
                j--;
            }
        }
        v[j + 1] = currentValue;
    }
}

void sorting(vector<int> &v, int j, int currentValue) {
    if(j < 0) {
        v[j + 1] = currentValue;
        return;
    }

    if(v[j] <= currentValue) {
        v[j + 1] = currentValue;
        return;
    }
    
    if(v[j] > currentValue) {
        v[j + 1] = v[j];
    }
    sorting(v, j - 1, currentValue);
}

void insertionSortRec_Helper(vector<int> &v, int start, int lastIndex) {
    if(start > lastIndex) {
        return;
    }
    int currentValue = v[start];
    int j = start - 1;
    sorting(v, j, currentValue);
    insertionSortRec_Helper(v, start + 1, lastIndex);
}

void insertionSortRec(vector<int> &v) {
    if(v.empty() || v.size() == 1) {
        return;
    }
    insertionSortRec_Helper(v, 1, v.size() - 1);
}

int main() {
    int size;
    cin>>size;

    vector<int> v(size);
    for(int i = 0; i < size; i++) {
        cin>>v[i];
    }
    insertionSortRec(v);
    for(int i = 0; i < size; i++) {
        cout<<v[i];
    }
}