#include <iostream>
using namespace std;

int main()
{
    int num;

    cout << "Enter a positive number: ";
    cin >> num;

    try
    {
        if (num < 0)
        {
            throw num;
        }

        cout << "Number = " << num;
    }
    catch (int x)
    {
        cout << "Exception: Negative number "
             << x << " is not allowed!";
    }

    return 0;
}