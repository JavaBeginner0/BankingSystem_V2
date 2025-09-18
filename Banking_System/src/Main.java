import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

import static java.lang.System.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Scanner userS = new Scanner(in);
        mainLoop :while (true){

            String[] userPassKey = func.Login();

            if (userPassKey== null){
                if (func.CN()){
                    continue ;
                }
                break ;
            }
            //System.out.printf("from main : userId= %s, pass = %s",userPassKey[0],userPassKey[1]);
            BankAcc account = data.accounts.get(userPassKey[1]);
            Integer iPUserId = Integer.parseInt(account.PUserId);
            //Map<Integer,String> userTxs = new HashMap<>(10);
            Map<Integer,String> userHash = new HashMap<>(10);
            userHash = data.usersTxs.get(iPUserId);
            if (iPUserId>0){
                for (Integer i = 0;i<userHash.size();i++){

                }
            }

            //System.out.println("from main : "+account.PUserId);
            account.balance= data.publicUserBalance.get(Integer.parseInt(account.PUserId));



            loginLoop:do {
                out.print("what do you wanna do first?\n1-Deposit\n2-Withdraw\n3-Transfer\n4-Check your balance\n5-Check your lase 10 txs\n6-Log out\n7-Finish\n8-Change your Password\n9-Check you Public Id\nyour selection: ");


                String userSelection = userS.nextLine();
                NL();

                switch (userSelection) {

                    case "1":
                        try {
                            out.print("how much do you wanna deposit: ");
                            Double dAmount = userS.nextDouble();
                            userS.nextLine();
                            NL();
                            account.deposit(dAmount);

                            if (func.CN()) {
                                continue loginLoop;
                            } else break loginLoop;
                        }
                        catch (InputMismatchException e){
                            out.println("it wasn't an number");
                            if (func.CN()) {
                                continue loginLoop;
                            } else break loginLoop;
                        }



                    case "2":

                        try {
                            out.print("how much do you wanna Withdraw: ");
                            Double wAmount = userS.nextDouble();
                            userS.nextLine();
                            NL();
                            account.withdraw(wAmount);
                            if (func.CN()) {
                                continue loginLoop;
                            } else break loginLoop;
                        }
                        catch (InputMismatchException e){
                            out.println("it wasn't a number");
                            if (func.CN()) {
                                continue loginLoop;
                            } else break loginLoop;
                        }


                    case "3":
                        try {
                            out.print("how much do you wanna send: ");
                            Double tAmount = userS.nextDouble();
                            NL();
                            userS.nextLine();
                            out.print("Enter him ID: ");
                            Integer tId = userS.nextInt();
                            NL();
                            userS.nextLine();
                            if(!account.transfer(tId,tAmount)){
                                if(func.CN()){
                                    continue loginLoop;
                                }
                                break loginLoop;
                            }
                        }
                        catch (InputMismatchException e){
                            out.println("it wasn't a number");
                            if(func.CN()){
                                continue loginLoop;
                            }
                            break loginLoop;
                        }



                    case "4":
                        account.CheckBalance();
                        if (func.CN()) {
                            continue loginLoop;
                        } else break loginLoop;


                    case "5":
                        out.println("transfer txs won't be visable right now");
                        account.CheckTxs();
                        //out.println("this function isn't avilable right now");
                        if (func.CN()){
                            continue loginLoop;
                        }
                        break loginLoop;


                    case "6":
                        continue mainLoop;

                    case "7":
                        break mainLoop;

                    case "8":

                            out.print("Enter your new Password: ");
                            String newPass =userS.nextLine();
                            String newPassKWy = userPassKey[0];
                            newPassKWy += newPass;
                            func.ChangePass(account,userPassKey[1],newPassKWy);
                            break loginLoop;



                    case "9":
                        out.println("your Public Id: "+account.PUserId);
                        if (func.CN()){
                            continue loginLoop;
                        }
                        break loginLoop;


                    default:
                        if (func.CN()) {
                            continue loginLoop;
                        } else break mainLoop;

                }
            }while (true);

        }
        userS.close();
    }

    static void NL(){
        out.println();
    }
}