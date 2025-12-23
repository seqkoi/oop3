package entities;

public class Donation {
    private int id;
    private int donorId;
    private int charityId;
    private double amount;

    public Donation(int id, int donorId, int charityId, double amount) {
        this.id = id;
        this.donorId = donorId;
        this.charityId = charityId;
        this.amount = amount;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getDonorId() { return donorId; }
    public void setDonorId(int donorId) { this.donorId = donorId; }

    public int getCharityId() { return charityId; }
    public void setCharityId(int charityId) { this.charityId = charityId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    @Override
    public String toString() {
        return "sex.Donation{id=" + id + ", donorId=" + donorId + ", charityId=" + charityId + ", amount=" + amount + "}";
    }
}
