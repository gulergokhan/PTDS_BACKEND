package com.g.ptds.config;

import com.g.ptds.domain.Attendance;
import com.g.ptds.domain.Staff;
import com.g.ptds.domain.Visitor;
import com.g.ptds.domain.Staff.Role;
import com.g.ptds.repository.AttendanceRepository;
import com.g.ptds.repository.StaffRepository;
import com.g.ptds.repository.VisitorRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Random;

@Component
public class DataSeeder implements CommandLineRunner {

    private final boolean seed;
    private final boolean reset;
    private final StaffRepository staffRepo;
    private final AttendanceRepository attRepo;
    private final VisitorRepository visRepo;

    public DataSeeder(
            @Value("${ptds.seed:false}") boolean seed,
            @Value("${ptds.reset:false}") boolean reset,
            StaffRepository staffRepo,
            AttendanceRepository attRepo,
            VisitorRepository visRepo) {
        this.seed = seed;
        this.reset = reset;
        this.staffRepo = staffRepo;
        this.attRepo = attRepo;
        this.visRepo = visRepo;
    }

    @Override
    public void run(String... args) {
        if (!seed) return;

        if (reset) {
            visRepo.deleteAll();
            attRepo.deleteAll();
            staffRepo.deleteAll();
        } else {
            if (staffRepo.count() > 0 || attRepo.count() > 0) return;
        }

        Random r = new Random();

        String[] first = {
                "Ahmet","Ayse","Mehmet","Zeynep","Ali","Elif","Mert","Deniz","Burak","Ece",
                "Cem","Sude","Can","Cansu","Serkan","Derya","Onur","Pelin","Gokhan","Irem",
                "Emre","Selin","Kaan","Buse","Hakan","Nisa","Berk","Melis","Umut","Ilker"
        };
        String[] last  = {"Yilmaz","Kaya","Demir","Celik","Sahin","Yildiz","Aydin","Dogan","Kilic","Aslan","Kara","Koc"};


        for (int i=0;i<30;i++){
            Staff s = new Staff();
            s.setFirstName(first[i % first.length]);
            s.setLastName(last[(i*3) % last.length]);
            s.setEmail((s.getFirstName()+"."+s.getLastName()+"@botas.gov.tr").toLowerCase());
            s.setDepartment(i<10 ? "IT" : (i<20 ? "Operations" : "HR"));
            s.setTitle(i%5==0?"Specialist":"Engineer");
            s.setTcKn(genValidTckn());
            s.setPhoneNumber(genPhone());
            s.setHireDate(LocalDate.now().minusDays(200 + r.nextInt(300)));
            s.setActive(true);
            s.setRole(i<3 ? Role.ADMIN : (i<10 ? Role.MANAGER : Role.EMPLOYEE));
            staffRepo.save(s);
        }

        List<Staff> all = staffRepo.findAll();
        LocalDate today = LocalDate.now();


        for (Staff s : all) {
            LocalDate d = today.minusDays(1);
            int created = 0;
            while (created < 25) {
                if (d.getDayOfWeek()!=DayOfWeek.SATURDAY && d.getDayOfWeek()!=DayOfWeek.SUNDAY) {
                    if (r.nextDouble() < 0.82) {
                        Attendance a = new Attendance();
                        a.setStaff(s);
                        a.setDate(d);

                        int inMin = 8*60 + 5 + r.nextInt(140);
                        a.setCheckIn(LocalTime.of(inMin/60, inMin%60));

                        if (r.nextDouble() < 0.9) {
                            int lo = 12*60 + r.nextInt(46);
                            int li = lo + 30 + r.nextInt(40);
                            a.setLunchOut(LocalTime.of(lo/60, lo%60));
                            a.setLunchIn(LocalTime.of(li/60, li%60));
                        }

                        int outMin = 17*60 + r.nextInt(150);
                        a.setCheckOut(LocalTime.of(outMin/60, outMin%60));

                        a.setEntryType(r.nextDouble()<0.87 ? Attendance.EntryType.OWN_CARD : Attendance.EntryType.TEMP_CARD);
                        setInGate(a, r);
                        setOutGate(a, r, false);

                        attRepo.save(a);
                        created++;
                    }
                }
                d = d.minusDays(1);
            }
        }


        for (int i=0;i<all.size();i++){
            if (i >= 24) continue;
            Staff s = all.get(i);
            Attendance a = new Attendance();
            a.setStaff(s);
            a.setDate(today);

            int inMin = 8*60 + 5 + (i%12)*7 + r.nextInt(20);
            a.setCheckIn(LocalTime.of(inMin/60, inMin%60));

            double dice = r.nextDouble();
            if (dice < 0.10) {
                int lo = 12*60 + r.nextInt(40);
                a.setLunchOut(LocalTime.of(lo/60, lo%60)); // still out
            } else if (dice < 0.80) {
                int lo = 12*60 + r.nextInt(40);
                int li = lo + 30 + r.nextInt(35);
                a.setLunchOut(LocalTime.of(lo/60, lo%60));
                a.setLunchIn(LocalTime.of(li/60, li%60));
            }

            a.setEntryType((i % 4)==0 ? Attendance.EntryType.TEMP_CARD : Attendance.EntryType.OWN_CARD);
            setInGate(a, r);
            setOutGate(a, r, true);

            attRepo.save(a);
        }


            for (int i = 0; i < 5; i++) {
                Visitor v = new Visitor();
                v.setName("Visitor T-" + (i + 1));
                v.setCompany(i % 2 == 0 ? "Partner Ltd" : "Customer Inc");
                v.setPurpose(i % 2 == 0 ? "Meeting" : "Delivery");
                v.setDate(today);
                int inMin = 8 * 60 + 30 + r.nextInt(540);
                v.setCheckIn(LocalTime.of(inMin / 60, inMin % 60));
                if (r.nextDouble() < 0.75) {
                    int outMin = Math.min(inMin + 35 + r.nextInt(180), 19 * 60 + 20);
                    v.setCheckOut(LocalTime.of(outMin / 60, outMin % 60));
                }
                v.setHostStaff(all.get(r.nextInt(all.size())));
                visRepo.save(v);
            }
            for (int day = 1; day <= 7; day++) {
                LocalDate d = today.minusDays(day);
                for (int i = 0; i < 3; i++) {
                    Visitor v = new Visitor();
                    v.setName("Visitor P" + day + "-" + (i + 1));
                    v.setCompany(i % 2 == 0 ? "Contractor" : "Supplier");
                    v.setPurpose(i % 2 == 0 ? "Contract" : "Offer");
                    v.setDate(d);
                    int inMin = 9 * 60 + r.nextInt(360);
                    v.setCheckIn(LocalTime.of(inMin / 60, inMin % 60));
                    int outMin = inMin + 40 + r.nextInt(200);
                    v.setCheckOut(LocalTime.of(outMin / 60, outMin % 60));
                    v.setHostStaff(all.get(r.nextInt(all.size())));
                    visRepo.save(v);
                }
            }

        }
    

    private static void setInGate(Attendance a, Random r){
        String inB = r.nextDouble()<0.65 ? "A1" : "A2";
        a.setInBuilding(inB);
        a.setInFloor(1 + r.nextInt(6));
        a.setInDoor(1 + r.nextInt(8));
    }
    private static void setOutGate(Attendance a, Random r, boolean canMirror){
        String base = a.getInBuilding()!=null ? a.getInBuilding() : (r.nextBoolean()?"A1":"A2");
        String outB = (canMirror && r.nextDouble()<0.75) ? base : (base.equals("A1") ? "A2" : "A1");
        a.setOutBuilding(outB);
        a.setOutFloor(1 + r.nextInt(6));
        a.setOutDoor(1 + r.nextInt(8));
    }

    private static String genPhone(){
        Random r = new Random();
        StringBuilder sb = new StringBuilder("05");
        for(int i=0;i<9;i++) sb.append(r.nextInt(10));
        return sb.toString();
    }
    private static String genValidTckn() {
        Random r = new Random();
        int[] d = new int[11];
        d[0] = 1 + r.nextInt(9);
        for (int i = 1; i < 9; i++) d[i] = r.nextInt(10);
        int oddSum = d[0] + d[2] + d[4] + d[6] + d[8];
        int evenSum = d[1] + d[3] + d[5] + d[7];
        d[9] = ((7 * oddSum) - evenSum) % 10;
        int sum10 = 0; for (int i = 0; i < 10; i++) sum10 += d[i];
        d[10] = sum10 % 10;
        StringBuilder sb = new StringBuilder();
        for (int x : d) sb.append(x);
        return sb.toString();
    }
}
