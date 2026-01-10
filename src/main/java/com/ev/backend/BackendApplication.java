package com.ev.backend;

import com.ev.backend.entity.Station;
import com.ev.backend.entity.StationStatus;
import com.ev.backend.entity.User;
import com.ev.backend.repository.ReservationRepository;
import com.ev.backend.repository.StationRepository;
import com.ev.backend.repository.UserRepository;
import com.ev.backend.service.ChargerType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.List;

@SpringBootApplication
@EnableScheduling
public class BackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(
            UserRepository userRepo,
            StationRepository stationRepo,
            ReservationRepository reservationRepo
    ) {
        return args -> {

            // ================= USER =================
            if (userRepo.count() == 0) {
                User u = new User();
                u.setName("Test User");
                u.setEmail("test@test.com");
                u.setPassword("1234");
                u.setRole("USER");
                userRepo.save(u);
            }

            // ================= IRBID =================
            Station i1 = new Station();
            i1.setName("Manaseer EV Charging Station - Irbid");
            i1.setLatitude(32.5547);
            i1.setLongitude(35.8498);
            i1.setStatus(StationStatus.AVAILABLE);
            i1.setPowerKw(50);
            i1.setPricePerKwh(0.25);
            i1.setChargerTypes(List.of(
                    ChargerType.CCS2,
                    ChargerType.GBT_DC,
                    ChargerType.CHADEMO
            ));
            stationRepo.save(i1);

            Station i2 = new Station();
            i2.setName("Irbid City Center EV Charger");
            i2.setLatitude(32.5419);
            i2.setLongitude(35.8573);
            i2.setStatus(StationStatus.AVAILABLE);
            i2.setPowerKw(22);
            i2.setPricePerKwh(0.20);
            i2.setChargerTypes(List.of(
                    ChargerType.TYPE2,
                    ChargerType.GBT_AC,
                    ChargerType.CHADEMO

            ));
            stationRepo.save(i2);

            Station i4 = new Station();
            i4.setName("Irbid Mall EV Charging");
            i4.setLatitude(32.5594);
            i4.setLongitude(35.8466);
            i4.setStatus(StationStatus.AVAILABLE);
            i4.setPowerKw(50);
            i4.setPricePerKwh(0.27);
            i4.setChargerTypes(List.of(
                    ChargerType.CCS2,
                    ChargerType.CHADEMO

            ));
            stationRepo.save(i4);

            Station i5 = new Station();
            i5.setName("Arabella Mall Irbid EV Station");
            i5.setLatitude(32.5488);
            i5.setLongitude(35.8411);
            i5.setStatus(StationStatus.AVAILABLE);
            i5.setPowerKw(22);
            i5.setPricePerKwh(0.20);
            i5.setChargerTypes(List.of(
                    ChargerType.TYPE2,
                    ChargerType.GBT_AC
            ));
            stationRepo.save(i5);

            // ================= RAMTHA =================
            Station r1 = new Station();
            r1.setName("Manaseer EV Station - Ramtha");
            r1.setLatitude(32.5586);
            r1.setLongitude(36.0084);
            r1.setStatus(StationStatus.AVAILABLE);
            r1.setPowerKw(50);
            r1.setPricePerKwh(0.25);
            r1.setChargerTypes(List.of(
                    ChargerType.CCS2,
                    ChargerType.TYPE2
            ));
            stationRepo.save(r1);

            Station r2 = new Station();
            r2.setName("Ramtha City EV Charging Point");
            r2.setLatitude(32.5603);
            r2.setLongitude(36.0069);
            r2.setStatus(StationStatus.AVAILABLE);
            r2.setPowerKw(22);
            r2.setPricePerKwh(0.18);
            r2.setChargerTypes(List.of(
                    ChargerType.TYPE2,
                    ChargerType.GBT_AC
            ));
            stationRepo.save(r2);

            Station r3 = new Station();
            r3.setName("Ramtha Public Services EV Station");
            r3.setLatitude(32.5532);
            r3.setLongitude(36.0137);
            r3.setStatus(StationStatus.AVAILABLE);
            r3.setPowerKw(22);
            r3.setPricePerKwh(0.18);
            r3.setChargerTypes(List.of(
                    ChargerType.TYPE2,
                    ChargerType.GBT_AC
            ));
            stationRepo.save(r3);

            Station r4 = new Station();
            r4.setName("Mahmoud Mefleh Al-Azaizeh EV Charging Station");
            r4.setLatitude(32.5589);
            r4.setLongitude(36.0105);
            r4.setStatus(StationStatus.AVAILABLE);
            r4.setPowerKw(50);
            r4.setPricePerKwh(0.25);
            r4.setChargerTypes(List.of(
                    ChargerType.CCS2,
                    ChargerType.GBT_DC,
                    ChargerType.CHADEMO
            ));
            stationRepo.save(r4);

            Station j1 = new Station();
            j1.setName("911 EV Charging Station - Near JUST");
            j1.setLatitude(32.5008);
            j1.setLongitude(35.9892);
            j1.setStatus(StationStatus.AVAILABLE);
            j1.setPowerKw(50);
            j1.setPricePerKwh(0.26);
            j1.setChargerTypes(List.of(
                    ChargerType.CCS2,
                    ChargerType.GBT_DC,
                    ChargerType.CCS1
            ));
            stationRepo.save(j1);



            // ================= AMMAN =================
            Station a1 = new Station();
            a1.setName("Abdali Mall EV Charging Station");
            a1.setLatitude(31.9566);
            a1.setLongitude(35.9084);
            a1.setStatus(StationStatus.AVAILABLE);
            a1.setPowerKw(150);
            a1.setPricePerKwh(0.30);
            a1.setChargerTypes(List.of(
                    ChargerType.CCS2,
                    ChargerType.GBT_DC,
                    ChargerType.GBT_AC,
                    ChargerType.TYPE1
            ));
            stationRepo.save(a1);

            Station a2 = new Station();
            a2.setName("Mecca Mall EV Charging");
            a2.setLatitude(31.9786);
            a2.setLongitude(35.8439);
            a2.setStatus(StationStatus.AVAILABLE);
            a2.setPowerKw(50);
            a2.setPricePerKwh(0.27);
            a2.setChargerTypes(List.of(
                    ChargerType.CCS2,
                    ChargerType.TYPE2
            ));
            stationRepo.save(a2);

            Station a3 = new Station();
            a3.setName("City Mall EV Station");
            a3.setLatitude(31.9815);
            a3.setLongitude(35.8431);
            a3.setStatus(StationStatus.AVAILABLE);
            a3.setPowerKw(22);
            a3.setPricePerKwh(0.22);
            a3.setChargerTypes(List.of(
                    ChargerType.TYPE2,
                    ChargerType.GBT_AC
            ));
            stationRepo.save(a3);

            Station a4 = new Station();
            a4.setName("Taj Mall EV Charging");
            a4.setLatitude(31.9531);
            a4.setLongitude(35.8892);
            a4.setStatus(StationStatus.AVAILABLE);
            a4.setPowerKw(50);
            a4.setPricePerKwh(0.28);
            a4.setChargerTypes(List.of(
                    ChargerType.CCS2,
                    ChargerType.GBT_DC
            ));
            stationRepo.save(a4);

            Station a5 = new Station();
            a5.setName("Abdoun EV Charging Point");
            a5.setLatitude(31.9465);
            a5.setLongitude(35.8856);
            a5.setStatus(StationStatus.AVAILABLE);
            a5.setPowerKw(22);
            a5.setPricePerKwh(0.20);
            a5.setChargerTypes(List.of(
                    ChargerType.TYPE2,
                    ChargerType.GBT_AC
            ));
            stationRepo.save(a5);

            Station a6 = new Station();
            a6.setName("Sweifieh EV Charging Station");
            a6.setLatitude(31.9498);
            a6.setLongitude(35.8624);
            a6.setStatus(StationStatus.AVAILABLE);
            a6.setPowerKw(50);
            a6.setPricePerKwh(0.27);
            a6.setChargerTypes(List.of(
                    ChargerType.CCS2,
                    ChargerType.CCS1
            ));
            stationRepo.save(a6);

            Station a7 = new Station();
            a7.setName("Dabouq EV Charging");
            a7.setLatitude(31.9979);
            a7.setLongitude(35.8326);
            a7.setStatus(StationStatus.AVAILABLE);
            a7.setPowerKw(22);
            a7.setPricePerKwh(0.20);
            a7.setChargerTypes(List.of(
                    ChargerType.TYPE2,
                    ChargerType.GBT_AC,
                    ChargerType.GBT_AC,
                    ChargerType.TYPE1
            ));
            stationRepo.save(a7);

            Station a8 = new Station();
            a8.setName("Airport Road EV Charging Station");
            a8.setLatitude(31.7224);
            a8.setLongitude(35.9931);
            a8.setStatus(StationStatus.AVAILABLE);
            a8.setPowerKw(150);
            a8.setPricePerKwh(0.32);
            a8.setChargerTypes(List.of(
                    ChargerType.CCS2,
                    ChargerType.GBT_DC
            ));
            stationRepo.save(a8);

            Station a9 = new Station();
            a9.setName("University of Jordan EV Station");
            a9.setLatitude(32.0152);
            a9.setLongitude(35.8750);
            a9.setStatus(StationStatus.AVAILABLE);
            a9.setPowerKw(22);
            a9.setPricePerKwh(0.18);
            a9.setChargerTypes(List.of(
                    ChargerType.TYPE2,
                    ChargerType.GBT_AC,
                    ChargerType.CCS1
            ));
            stationRepo.save(a9);

            Station a10 = new Station();
            a10.setName("7th Circle EV Charging");
            a10.setLatitude(31.9544);
            a10.setLongitude(35.8541);
            a10.setStatus(StationStatus.AVAILABLE);
            a10.setPowerKw(50);
            a10.setPricePerKwh(0.27);
            a10.setChargerTypes(List.of(
                    ChargerType.CCS2,
                    ChargerType.GBT_DC,
                    ChargerType.CCS1
            ));
            stationRepo.save(a10);
        };
    }
}
