package N25class;

import javax.print.attribute.standard.MediaSize;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.time.format.FormatStyle;
import java.util.Date;

public class n47_101_dateTimeFormat {
    public static void main(String[]args){
        OffsetDateTime e= OffsetDateTime.now();
        OffsetDateTime e1= OffsetDateTime.now();
        LocalDateTime dt = LocalDateTime.now();
        System.out.println(dt);
        DateTimeFormatter df = DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL);
        /*System.out.println(DateTimeFormatter.ISO_LOCAL_DATE.format(LocalDate.of(2018, 3, 9)));
        System.out.println(df);
    //    LocalDateTime.now();*/
        DateTimeFormatter d =DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println(d.format(dt)+"fg");
      //for print name of month and week
        String myDate = df.format(dt);

       System.out.println(myDate);

        DateTimeFormatter df2   = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
       System.out.println(e.format(df2));
    }
}
