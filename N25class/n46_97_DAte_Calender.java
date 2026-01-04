package N25class;

import java.util.Calendar;
import java.util.TimeZone;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class n46_97_DAte_Calender {
   public static void main(String[]args){
       //using util.calendar
       Calendar c =  Calendar.getInstance(TimeZone.getTimeZone("Asia/Singapore"));
       System.out.println(c.getTimeZone());
       System.out.println(c.getCalendarType());
       System.out.println("jo");
       // import time
       LocalDate date =  LocalDate.now();
       System.out.println("date"+date);
       LocalTime time = LocalTime.now();
       System.out.println("Time -  "+time);
       //before use formate
       LocalDateTime dt = LocalDateTime.now();
       System.out.println("Date And Time Before Formatting"+dt);
       //using formate method
       DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
System.out.println(myFormatObj);
//These method are deprecated
       //DAte class ---------import util.date
       Date d= new Date();
       System.out.println("these method"+d);
      System.out.println(d.getTime());
DateTimeFormatter f=DateTimeFormatter.ofPattern("HH:mm:ss");
LocalTime l = LocalTime.now();
       System.out.println(l.format(f));

   }

}
