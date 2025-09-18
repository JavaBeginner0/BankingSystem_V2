import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

public class func {

    static String[] create (){
        Random userId = new Random();
        Integer userID , pUserId ;
        Scanner scanner = new Scanner(System.in);
        String userName ,userPassKey;
        Boolean isExist;
        String[] returns = new String[2];


        System.out.print("enter your name: ");
        userName= scanner.nextLine();


        do {

            userID = userId.nextInt();


            isExist = CheckId(userID);
            if (!isExist) {
                data.usersIds.add(userID);
            }
        }while(isExist) ;

        do {
            pUserId = userId.nextInt();


            isExist = CheckId(pUserId);
            if (!isExist) {
                data.puplicIds.add(pUserId);
            }
        }while(isExist) ;

        //System.out.println("before create1 : "+pUserId);


        userPassKey = userID.toString();
        userPassKey+="0000";



        System.out.printf("Hi %s you've created a new account \nyour id: %s\nyour Password: \"0000\"\n",userName,userID.toString());


        BankAcc account = new BankAcc(pUserId.toString(),userName);
        data.accounts.put(userPassKey,account);
        data.publicUserBalance.put(pUserId,account.balance);
        data.usersTxs.put(pUserId,data.addTxsArray());
        //System.out.println("from create2 : "+pUserId);
        //System.out.println("from create object : "+ data.accounts.get(userPassKey).balance);
        //data.accounts.get(userPassKey).txs.put(1,"you dosn't have any txs yet");
        returns[0] = userID.toString();
        returns[1]= userPassKey;
        //System.out.printf("from create : userId= %s, pass = %s\n",returns[0],returns[1]);
        return returns;


    }

    static Boolean CheckId(Integer UserId){

        if (data.usersIds.size() == 0){
            return false;
        }
        for (Integer i : data.usersIds){
            //System.out.println("user id is : "+ i);
            if ( UserId <=0||i.equals(UserId)){
                //System.out.println("true");
                return true;
            }


        }
        //System.out.println("true");
        return false;
    }



    static String[] Login () {
        Scanner userScanner = new Scanner(System.in);
        String passKey = "";
        String[] returns = new String[2];

        while (true) {
            System.out.print("Do you have an Account? Y/N: ");
            String isExist = userScanner.nextLine();


            if (isExist.equals("y")  || isExist.equals("Y")) {

                System.out.print("enter your ID: ");
                String userId = userScanner.nextLine();

                System.out.print("enter your Password: ");
                String userPass = userScanner.nextLine();

                passKey = userId;
                passKey+=userPass;
                BankAcc account = data.accounts.get(passKey);
                if (account!=null){
                    returns[0]=userId;
                    returns[1]=passKey;
                    //System.out.printf("from login : userId= %s, pass = %s\n",returns[0],returns[1]);
                    return returns;
                }
                else {
                    System.out.print("this account dosn't exist , ");
                    if (CN()){
                        continue;
                    }
                    else break;
                }



            }



            else if (isExist.equals("n") || isExist.equals("N")) {


                String[] passKeyNewAcc = create();


                if (CN()) {
                    return passKeyNewAcc;

                }
                else{

                    System.out.println("you've log out");
                    return null;
                }
            }





            else{
               System.out.println("your selection wasn't right ");
               continue;
               /*if(CN()){
                   continue;
               }
               else return null;*/


            }


        }
        return null;
    }

    static boolean CN (){
        Scanner CN = new Scanner(System.in);
        while (true) {
            System.out.print("do you wanna 1_continue/2-finish?: ");
            String UserS = CN.next();
            if(UserS.equals("1")){
                return true;
            } else if (UserS.equals("2")) {
                return false;
            }
            else continue;



        }

    }


    static void ChangePass(BankAcc account ,String oldPass, String newPass){
        data.accounts.remove(oldPass);
        data.accounts.put(newPass,account);
        System.out.println("you've changed your Password");

    }

}