#include <iostream>
using namespace std;

int main()
{
    float balance, amount;

    cout << "Enter account balance: ";
    cin >> balance;

    cout << "Enter withdrawal amount: ";
    cin >> amount;

    try
    {
        if (amount <= 0)
        {
            throw "Invalid withdrawal amount!";
        }

        if (amount > balance)
        {
            throw "Insufficient balance!";
        }

        balance = balance - amount;

        cout << "Withdrawal successful!" << endl;
        cout << "Remaining balance = " << balance;
    }
    catch (const char* msg)
    {
        cout << "Exception: " << msg;
    }

    return 0;
}