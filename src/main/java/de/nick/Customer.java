package de.nick;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Customer extends Lotto{
    ArrayList<Integer> customerTicket = new ArrayList<Integer>();
    String name;
    int ticketNumbers;
    int money;
    public Customer(String customerName, int totalTickets, int money){
        this.name = customerName;
        this.ticketNumbers = totalTickets;
        this.money = money;
    }

    public void buyTicket(int amount){
        ticketNumbers = ticketNumbers + amount;
    }

    public void editTicket(int value1, int value2, int value3, int value4, int value5, int value6){
        Set<Integer> set = new HashSet<>(Arrays.asList(value1,value2,value3,value4,value5,value6));
  if(ticketNumbers > 0 && customerTicket.isEmpty() && set.size() == 6){
      customerTicket.add(value1);
      customerTicket.add(value2);
      customerTicket.add(value3);
      customerTicket.add(value4);
      customerTicket.add(value5);
      customerTicket.add(value6);
      ticketNumbers -= 1;
        }
  else if(!customerTicket.isEmpty()){
      System.out.println("You have to play your edited ticket first before creating a new one");
      return;
  } else if (set.size() != 6) {
      System.out.println("You can't choose a number twice");
      return;
  } else{
      return;
  }
    }
    public void playTicket(){
        int sameNumbers = 0;
        ArrayList<Integer> lottoNums  = Lotto.createNumbers();
      for(int i = 0; i< customerTicket.size(); i++){
          if(lottoNums.contains(customerTicket.get(i)) ){
              sameNumbers += 1;
          }
      }
      System.out.println("You got " + sameNumbers +" numbers correct the actual lottoNumbers were " + lottoNums.toString()
      + " Your numbers are " + customerTicket.toString());
if(sameNumbers == 1 ){
    money += 10;
}
if(sameNumbers == 2 ){
            money+= 40;
        }
if(sameNumbers == 3 ){
    money+= 150;
}
if(sameNumbers == 4 ){
    money+= 2400;
}
if(sameNumbers == 5 ){
    money+= 7800;
}
if(sameNumbers == 6 ){
    money+= 100000000;
    System.out.println("You got the jackpot");
}
    }
}
