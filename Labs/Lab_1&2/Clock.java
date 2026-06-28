/**
 * This class is an example for Egyptian Elearning University (EEL) 
 * Programming Techniques II (SWE 102), 2nd term 2010
 * It represents a clock and has three data fields 
 * @author Mohammad El-Ramly 
 * @version 1.00 2010/3/17
 */

public class Clock 
{  
    private int hours;
    private int minutes;
    private int seconds;
    
    ////////////////////////// Constructors ///////////////////////////////

    ////////////////////////// Setters and Getters ////////////////////////
    /** The setHour method assigns a given value to hours 
      * @param givenHour The value to set the hours data field to */
    public void setHour (int givenHour) {
       hours = givenHour;
    }
    
    /** The setMinutes method assigns a given value to minutes 
      * @param givenMinutes The value to set the minutes data field to */
    public void setMinutes (int givenMinutes) {
       minutes = givenMinutes;
    }
    
    /** The setSeconds method assigns a given value to seconds 
      * @param givenSeconds The value to set the seconds data field to */
    public void setSeconds (int givenSeconds) {
       seconds = givenSeconds;
    }
    
    /** The getHours method returns the value of the hours
      * @return returns the value of hours */
    public int getHours () {
       return hours;
    }
    
    /** The getMinutes method returns the value of the minutes
      * @return returns the value of minutes */
    public int getMinutes () {
       return minutes;
    }
    
    /** The getSeconds method returns the value of the seconds
      * @return returns the value of seconds */
    public int getSeconds () {
       return seconds;
    }
    
    ////////////////////////// Methods ////////////////////////////////////
     /** The setTime method sets the time to a given time
       * @param givenHours is the value to set hours to 
       * @param givenMinutes is the value to set minutes to 
       * @param givenSeconds is the value to set seconds to */
    
    public void setTime (int givenHours, int givenMinutes, int givenSeconds) {
       hours = givenHours;
       minutes = givenMinutes;
       seconds = givenSeconds;
    }
    
    /** The incrementHours method increases the number of hours by 1 */
    public void incrementHours () {
       hours++;
       if (hours == 24)
          hours = 0;
    }
    
    /** The incrementMinutes method increases the number of minutes by 1 */
    public void incrementMinutes () {
       minutes++;
       if (minutes == 60) {
          minutes = 0; 
          incrementHours ();
       }
    }
     
    /** The incrementSeconds method increases the number of seconds by 1 */
    public void incrementSeconds () {
       seconds++;
       if (seconds == 60) {
          seconds = 0; 
          incrementMinutes ();
       }
    }
        
    /** The displayTime displays the time in 24 hrs format */
    public void displayTime () {
       System.out.println ("Time is: " + hours + ":" + minutes + ":" + seconds);
    }    
    
    /** This is just a demo to show how the Clock works */    
    
    public static void main(String[] args) {
       Clock timer = new Clock ();
       timer.setTime (11,45,45);
       timer.displayTime ();
      
       System.out.println ("Now we will increase seconds 20 times");
       for (int i = 0; i < 20; i++) {
          timer.incrementSeconds ();
          timer.displayTime ();
       }

       System.out.println ("Now we will increase Minutes 20 times");
       for (int i = 0; i < 20; i++) {
          timer.incrementMinutes ();
          timer.displayTime ();
       }

       System.out.println ("Now we will increase Hours 20 times");
       for (int i = 0; i < 20; i++) {
          timer.incrementHours ();
          timer.displayTime ();
       }
    }
}
