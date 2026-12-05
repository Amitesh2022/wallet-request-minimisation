package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Library membership request","East privacy reviewer","Public service","Draft","SCOPE-17",LocalDate.now().plusDays(2),"Confirm the first reading and keep notes for the next check.",8,5));
  repo.insert("2",new DeskRecord.Input("Trade portal enrolment","Operations desk","Member service","Reviewing","SCOPE-18",LocalDate.now().plusDays(6),"Compare the sample record with the latest plan.",9,7));
  repo.insert("3",new DeskRecord.Input("Permit identity check","West review team","Business portal","Approved","SCOPE-19",LocalDate.now().plusDays(10),"The assigned reviewer confirmed the sample result and recorded the evidence.",3,5));
  repo.insert("4",new DeskRecord.Input("Sports membership scope","East privacy reviewer","Public service","Draft","SCOPE-21",LocalDate.now().plusDays(14),"Follow up with the owner before the next review.",7,5));
  repo.insert("5",new DeskRecord.Input("Supplier account request","Operations desk","Member service","Reviewing","SCOPE-22",LocalDate.now().plusDays(18),"Check the remaining gap against the agreed scope.",10,7));
  repo.insert("6",new DeskRecord.Input("County service scope","West review team","Business portal","Approved","SCOPE-23",LocalDate.now().plusDays(22),"The reviewer confirmed the recorded values and closed the sample.",4,6));
  }};
 }
}
