package app ;

import entities.Donor;
import entities.Charity;
import entities.Donation;
import repositories.DonorRepository;
import repositories.CharityRepository;
import repositories.DonationRepository;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try {

            DonorRepository donorRepo = new DonorRepository();
            CharityRepository charityRepo = new CharityRepository();
            DonationRepository donationRepo = new DonationRepository();

            Donor donor1 = donorRepo.create(new Donor(0, "Ali", "ali1@mail.com"));
            Donor donor2 = donorRepo.create(new Donor(0, "Ayan", "ayan1@mail.com"));

            Charity charity1 = charityRepo.create(new Charity(0, "Save Children", "Education"));
            Charity charity2 = charityRepo.create(new Charity(0, "Green Earth", "Environment"));

            Donation donation1 = donationRepo.create(new Donation(0, donor1.getId(), charity1.getId(), 100.0));
            Donation donation2 = donationRepo.create(new Donation(0, donor2.getId(), charity2.getId(), 150.0));

            System.out.println(donor1);
            System.out.println(donor2);
            System.out.println(charity1);
            System.out.println(charity2);
            System.out.println(donation1);
            System.out.println(donation2);

            if (donation1.getAmount() > donation2.getAmount()) {
                System.out.println("sex.Donation 1 is larger");
            } else {
                System.out.println("sex.Donation 2 is larger");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
