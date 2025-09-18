import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class BankAcc {

    String PUserId ,userName;
    double balance = 0;
    Map<Integer,String> txs = new HashMap<>() ;

    BankAcc(String PublicId,String name ){
        PUserId = PublicId;
        userName = name;
    }

    void txs (double amount,String op , String reciverId,String tx){

        Double newBal ;
        System.out.println(this.txs.size());
      if (this.txs.size()==0){
          //System.out.println("case1");
          if (op.equals("D")){
              newBal = this.balance - amount;
              this.txs.put(0,"TX: 1 succes deposit , your balance before: "+newBal+"your current Balance is: "+ this.balance);
          } else if (op.equals("W")) {
              newBal = this.balance + amount;
              this.txs.put(0,"\"TX: 1 succes Withdraw , your balance before: "+newBal+"your current Balance is: "+ this.balance);

          }

      } else if (this.txs.size()==10) {
          //System.out.println("case2");

          String value = this.txs.get(0);
          String value2 = this.txs.get(1);
          if (op.equals("D")){
              newBal = this.balance - amount;

              this.txs.put(0,"succes Withdraw , your balance before: "+newBal+"your current Balance is: "+ this.balance);
              this.txs.put(1,value);

          } else if (op.equals("W")) {
              newBal = this.balance + amount;
              this.txs.put(0,"succes Withdraw , your balance before: "+newBal+"your current Balance is: "+ this.balance);
              this.txs.put(1,value);

          }


          for (int key = 1 ;key < 10 ;key ++){

              if (key == 1){

                  this.txs.put(key+1,value2);
              }
              String oldValue = this.txs.get(key+1);
              value = this.txs.get(key);
              this.txs.put(key+1,value);




          }
      } else {
          //System.out.println("case3");
          int key = this.txs.size();
          int key2 = key+1;
          if (op.equals("D")){
              newBal = this.balance - amount;
              this.txs.put(key,"TX: "+ key2+" succes deposit , your balance before: "+newBal+"your current Balance is: "+ this.balance);
          } else if (op.equals("W")) {
              newBal = this.balance + amount;
              this.txs.put(key,"TX: "+ key2+" succes Withdraw , your balance before: "+newBal+"your current Balance is: "+ this.balance);

          }

      }








        /*for(int key = 0;key <=this.txs.size();key++){

            if (op.equals("R")){

                HashMap<Integer,String> toAdd = new HashMap<>(10);
                try {
                    data.usersTxs.get(reciverId).size();
                }
                catch (NullPointerException e){
                    if(data.usersTxs.get(Integer.parseInt(reciverId)).size()==10){
                        toAdd.put(1,"you've recived: "+amount+" from: "+this.PUserId);
                    }

                    toAdd.put(data.usersTxs.get(Integer.parseInt(reciverId)).size()-1,"you've recived: "+amount+" from: "+this.PUserId);
                    break;
                }
                if(data.usersTxs.get(reciverId).size()==0){
                    toAdd.put(1,"you've recived: "+amount+" from: "+this.PUserId);
                    data.usersTxs.put(Integer.parseInt(reciverId),toAdd);
                }
                else {

                    if(data.usersTxs.get(Integer.parseInt(reciverId)).size()==10){
                        toAdd.put(1,"you've recived: "+amount+" from: "+this.PUserId);
                    }

                    toAdd.put(data.usersTxs.get(Integer.parseInt(reciverId)).size()-1,"you've recived: "+amount+" from: "+this.PUserId);
                }




            }

            //System.out.println("add tx is start");
            if(this.txs.size()>0){
                //System.out.println("from bankacc txs size: "+this.txs.size());

                if (!txs.get(key).isEmpty()){


                    key++;
                    if(op.equals("T")){
                        txs.put(key,"tx "+ key + "Succes transfer to: "+reciverId+" your balance before: "+oldBal+ " your current balance is: "+this.balance);
                        return;
                    } else if (op.equals("I")) {
                        this.txs.put(key , tx);
                    }
                    txs.put(key,"tx "+ key + ": your balance before: "+oldBal+ " your current balance is: "+this.balance);
                    return;
                }
                txs.put(10,key+ "tx "+ key + " your balance before: "+oldBal+ " your current balance is: "+this.balance);
            }



            if (op.equals("I")) {
                this.txs.put(key , tx);
            }
            Integer calc = key;
            calc+=1;
             txs.put(key,"tx "+ calc + ": your balance before: "+oldBal+ " your current balance is: "+this.balance);
             return;

        }*/

    }

    void deposit(double amount){

        System.out.printf("you've deposit: %f your balance before this was: %f your current balance is: %f\n",amount,this.balance,this.balance+amount);
        this.balance += amount;
        data.publicUserBalance.put(Integer.parseInt(this.PUserId),this.balance);
        this.txs(amount,"D","0000","");
    }

    void withdraw(double amount){

       if (amount<= this.balance) {
           System.out.printf("you've withdraw: %f your balance before this was: %f your current balance is: %f\n",amount,this.balance,this.balance-amount);
           this.balance-=amount;
           data.publicUserBalance.put(Integer.parseInt(this.PUserId),this.balance);
           this.txs(amount,"W","0000","");
       return;
       }
       System.out.printf("you don't have enough money , your current balance is: %f\n",this.balance);
    }

    void CheckBalance (){
        System.out.printf("your2 Current Balance is: %f\n",this.balance);
    }

    void CheckTxs(){
        //System.out.println("that sizs is : "+ this.txs.size());
        if (this.txs.size()>0){
            System.out.println("done here");
            for (int i = 0 ;i < this.txs.size();i++){
                System.out.println(this.txs.get(i));
            }
        }
        else {

        }

    }



    Boolean transfer(Integer userId , Double amount){

        Double isExist = data.publicUserBalance.get(userId);
        if (isExist == null){
            //System.out.println("this user isn't Exist");
            return false;
        }

        if (this.balance>=amount){
            Double newBal = this.balance;
            Double oldBal = this.balance;
            newBal-= amount;
                this.balance = newBal;
                data.publicUserBalance.put(Integer.parseInt(this.PUserId),newBal);
                Double reciverBalance = data.publicUserBalance.get(userId);
                reciverBalance+= amount;
                data.publicUserBalance.put(userId,reciverBalance);
                System.out.printf(" Succes transfer to : %s your Balance before: %s your current balance is: %s",userId,oldBal,newBal);
                //this.txs(amount,"ST",userId.toString(),"");
                //this.txs(amount,"RT",userId.toString(),"");
                return true;
    } else {
            System.out.println("you don't have enough money , your ccurrent Balance is: %f"+this.balance);
        }
        return false;

    }


}
