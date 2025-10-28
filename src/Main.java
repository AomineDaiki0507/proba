//import java.util.Random;

public class Main {
    public static void main(String[] args) {

//        Random random = new Random();
//
//        int love;
//
//        love = random.nextInt(101);
//
//        System.out.println("Bektur sana "+love+" veriyor");
//        System.out.println("Davolen\n net ne dovolen\n NEEEEEET Bektur jmot");
        int number = 0;
        if (number < 0) {
            System.out.println("Invalid number");
        } else if (number > 0) {
            System.out.println("POzitiv number");
        }
          else {
            System.out.println("Number is zero");
        }
            boolean hasId = false;
            double balance = 27920;
             boolean isAKKowed = balance >= 25000.00 && hasId;

             if (isAKKowed) {
                 System.out.println("You have enough balance");
             }
             else {
                 System.out.println("You have not enough balance");
             }

             // switch
        int day = 1;
//              switch (day) {
//                 case 1:
//                  case 2:
//                  case 3:
//                  case 4:
//                  case 5:
//                                      System.out.println("eto 5");
//                                      break;
//                  case  6:
//                  case  7:
//                                              System.out.println("eto 7");
//                                          break;
//                  default:
//                      System.out.println("Invalid day");
//              }

              String dayTYPE = switch (day) {
                  case 1, 2, 3, 4, 5 -> {
                      System.out.println("dayTYPE");
                      System.out.println("dayTYPE");
                      System.out.println("dayTYPE");
                      System.out.println("dayTYPE");
                      yield "bash orup ketti";
                  }
                  case 6, 7 -> "oddih";
                  default -> "Invalid day";
              };

        System.out.println(dayTYPE);
        }
    }// protected praived