
import java.lang.Math;
import java.text.DecimalFormat;
import java.util.Random;
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
            DecimalFormat df = new DecimalFormat("0.##");
            System.out.println("Simulation starting...");
            System.out.println( "Enter a number 1 - 4 each the samples or 'r' for random");
            String input = "";
            input = forcePI(input, new Scanner(System.in));
            double probOfArr=0;
            double probOfDep=0;
            int maxWaitingTime = 0;
            Random random = new Random();
            Random random2 = new Random();

        if (input.equals("r")) {
            System.out.println("Random input selected.");
        probOfArr= Math.random()/(4*Math.random());
        //creates a random that its values are more likely to be around 0.25
        probOfDep= Math.random()/(4*Math.random());
        //this helps having less crashes
        maxWaitingTime =
          random2.nextInt(3)
        + random2.nextInt(3)
        + 2; // Random waiting time between 2 and 6 minutes
        } else {
            switch (input) {
                case "1":
                    probOfArr = 0.05;
                    probOfDep = 0.05;
                    maxWaitingTime = 2; // Set max waiting time for case 1
                    break;
                case "2":
                    probOfArr = 0.10;
                    probOfDep = 0.10;
                    maxWaitingTime = 5; // Set max waiting time for case 2
                    break;
                case "3":
                    probOfArr = 0.05;
                    probOfDep = 0.05;
                    maxWaitingTime = 2; // Set max waiting time for case 3
                    break;
                case "4":
                    probOfArr = 0.1;
                    probOfDep = 0.1;
                    maxWaitingTime = 5; // Set max waiting time for case 4
                    break;
            } 
            
        }

        Queue<Plane> arrivalQueue = new LinkedList<>();
        Queue<Plane> departureQueue = new LinkedList<>();
        int currentTime = 0;
        double probabilityOfArrival=(int)(probOfArr * 100);// in percentage
        double probabilityOfDeparture=(int)(probOfDep * 100);// in percentage 
        Plane curplane = null;
        int hold = 0;
        int crashes = 0;
        int totalWaitToLand = 0;
        int totalWaitToDepart = 0;
        int lands = 0;
        int departs= 0;
        
        final int minsToTakeOff = 2;
        final int minsToLand = 4;

        for (currentTime = 0; currentTime < 6000; currentTime++) {
            if (random.nextInt(100) < probabilityOfArrival) {
                arrivalQueue.enqueue(new Plane("Plane " + arrivalQueue.getCount(), currentTime));
                //System.out.println("Plane " + plane.getId() + " has arrived at time " + currentTime);
            }
            if (random.nextInt(100) < probabilityOfDeparture) {
                departureQueue.enqueue(new Plane("Plane " + departureQueue.getCount(), currentTime));
                //System.out.println("Plane " + plane.getId() + " has departed at time " + currentTime);
            }
                        //we have a busy arrival queue case
            if (!arrivalQueue.isEmpty() && hold == 0) {
                curplane = arrivalQueue.dequeue();
                while (currentTime - curplane.getTimestamp() > maxWaitingTime) {
                    System.out.println("Plane " + curplane.getId() + " has crashed at time " + currentTime);
                    crashes++;
                    if (!arrivalQueue.isEmpty()) {
                        curplane = arrivalQueue.dequeue();
                    } else {
                        curplane = null;
                        break;
                    }

                }
                if (curplane != null) {
                    System.out.println("Plane " + curplane.getId() + " is landing at time " + currentTime);
                    hold = minsToLand;
                    totalWaitToLand = totalWaitToLand + currentTime - curplane.getTimestamp();
                    lands++;
                }
            }
            else if (!departureQueue.isEmpty() && hold == 0) {
                curplane = departureQueue.dequeue();
                System.out.println("Plane " + curplane.getId() + " is taking off at time " + currentTime);
                hold = minsToTakeOff;
                totalWaitToDepart = totalWaitToDepart + currentTime - curplane.getTimestamp();
                departs++;
            }
            
            currentTime++;
            if (hold > 0) {
                hold--;
            }
        }
    printReport(probabilityOfArrival, probabilityOfDeparture, crashes, lands, departs, totalWaitToDepart, totalWaitToLand, maxWaitingTime, df);
    }
    private static void printReport(double probabilityOfArrival, double probabilityOfDeparture, int crashes, int lands, int departs,
        int totalWaitToDepart, int totalWaitToLand, int maxWaitingTime, DecimalFormat df)
    {
        System.out.println();
        System.out.println("Simulation report:");
        System.out.println("Amount of minutes to land: 4");
        System.out.println("Amount of minutes to take off: 2");
        System.out.println("Probability of arrival during a minute: " + probabilityOfArrival +"%");
        System.out.println("Average amount of time between planes to land: "+ df.format(100/probabilityOfArrival) + "minutes");
        System.out.println("Probability of departure during a minute: "+probabilityOfDeparture+"%");
        System.out.println("Average amount of time between planes to take off: "+ df.format(100/probabilityOfDeparture)+ "minutes");
        System.out.println("Maximum amount of time in the air before crashing: " + maxWaitingTime);
        System.out.println("Total simulation minutes: 6000");
        System.out.println();
        System.out.println("Number of planes taken off: " + departs);
        System.out.println("Number of planes landed: " + lands);
        System.out.println("Number of planes crashed: " + crashes);
        if (departs!=0){
            double avg =(double)totalWaitToDepart/(double)departs;
            System.out.println("Average waiting time for taking off: "+ df.format(avg));
        }
        if (lands!=0){
            double avg1 = (double)totalWaitToLand/(double)lands;
            System.out.println("Average waiting time for landing: " + df.format(avg1));
        }
    }
    static String forcePI(String input, Scanner scanner) {
        input = scanner.next();
        if (input.matches("[rR1234]")) {
            return input;
        }
        else {
            System.out.println("Invalid input. Please enter a number between 1 and 4 or 'r' for random.");
            return forcePI(input, new Scanner(System.in));
        }
    }
}
  