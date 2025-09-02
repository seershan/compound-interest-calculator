Compound Interest Calculator 💰

This is a simple Java console application that calculates compound interest based on user input.
It takes the principal amount, interest rate, number of times interest compounds per year, and duration in years, then outputs the final accumulated amount.

The program also supports currency symbols — users can choose between Rupees (₹) or Dollars ($).

📌 Features

Input principal, interest rate, compounding frequency, and years.

Calculates compound interest using the formula:

𝐴
=
𝑃
×
(
1
+
𝑟
𝑛
)
𝑛
𝑡
A=P×(1+
n
r
	​

)
nt

Where:

𝐴
A = Final amount

𝑃
P = Principal

𝑟
r = Annual interest rate (decimal)

𝑛
n = Times compounded per year

𝑡
t = Years

Supports currency selection (₹ for Rupees, $ for Dollars).

Displays the result formatted to two decimal places.

🚀 How to Run

Make sure you have Java (JDK 8 or above) installed.

java -version


Compile the program:

javac compound_interest_calc_11.java


Run the program:

java compound_interest_calc_11

🖥️ Example Run
Enter the principal amount: 10000
Enter the interest rate (in %): 5
Enter the # of times compounds per year: 4
Enter the # of years: 10
Type R for Rupees ₹ and D Dollars $: R
The amount after 10 years is ₹16436.19

📂 Project Structure
compound_interest_calc_11.java   # Main source code
README.md                        # Documentation

🛠️ Technologies Used

Java (Core, Scanner, Math library)

✨ Future Improvements

Add support for more currencies.

Provide a breakdown of compound interest year by year.

Create a GUI version using JavaFX or Swing.

Export results to a file (CSV or TXT).
