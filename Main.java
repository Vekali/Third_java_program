//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
     //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
     // to see how IntelliJ IDEA suggests fixing it.
     System.out.println("Hello world\n");
     System.out.print("Sum of these numbers is = ");
     int num1 = 7;
     int num2 = 3;
     int num3 = 8;
     int sum = num1 + num2 + num3;
     System.out.println(sum);

     System.out.print("Multiplication of these number is = ");
     int multi = num1 * num2 * num3;
     System.out.println(multi);

     System.out.print("Difference of these numbers is = ");
     int Diff = num1 - num2 - num3;
     System.out.println(Diff);

     System.out.print("Division of these numbers is = ");
     double Div = (double) num1 / num2 / num3;
     System.out.println(Div);
}