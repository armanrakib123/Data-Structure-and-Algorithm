	#include<bits/stdc++.h>
using namespace std;
void generate_parenthesis(int n,string out,int open,int close){
    if(open+close==2*n){
        cout<<out<<" ";
    }


    if(open<n){
        out.push_back('(');
        generate_parenthesis(n,out,open+1,close);

        out.pop_back();
    }
    if(close<open){
        out.push_back(')');
        generate_parenthesis(n,out,open,close+1);
    }
}
int main(){
    string out;
    int n;
    cin>>n;
    generate_parenthesis(n,out,0,0);
}
