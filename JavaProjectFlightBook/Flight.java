package JavaProjectFlightBook;

public class Flight {
    private String Flightname;
    private String Flightnumber;
    private String dastination;
    private String departureTime;
    private String arrivalTime;
    private int capacity;
    private int Bookseat;
 public Flight(String Flightname,String Flightnumber,String dastination,String departureTime,String arrivalTime,int capacity,int Bookseat){
     this.Flightname=Flightname;
     this.Flightnumber=Flightnumber;
     this.dastination=dastination;
     this.departureTime=departureTime;
     this.arrivalTime=arrivalTime;
     this.capacity=capacity;
     this.Bookseat=0;
 }
 public boolean CheackAvailability(){
     return Bookseat<capacity;
 }
 public void bookseat(){
     if(CheackAvailability()){
         Bookseat++;
     }else{
         System.out.println("No seat available");
     }
 }
 public void cancelseat(){
     if(Bookseat>0){
         Bookseat--;
     }
 }
 public void ShowSchedule(){
     System.out.println("Flight:-" + Flightname + " Flightnumber:-" + Flightnumber + " Dastination:-" + dastination +
             " Departure Time:-" + departureTime + " Arrival Time:-" + arrivalTime);
 }

}
