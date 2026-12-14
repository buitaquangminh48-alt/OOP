package DE_THAM_KHAO_2.Cau_1;

import java.util.ArrayList;

public class Pharmacy {

    public Pharmacy(String pharmacyName, ArrayList<Medicine> lstMedicine) {
        this.pharmacyName = pharmacyName;
        this.lstMedicine = lstMedicine;
    }

    private String pharmacyName;
    private ArrayList<Medicine> lstMedicine;

    public String getPharmacyName() {
        return pharmacyName;
    }

    public void setPharmacyName(String pharmacyName) {
        this.pharmacyName = pharmacyName;
    }

    public ArrayList<Medicine> getLstMedicine() {
        return lstMedicine;
    }

    public void setMedicines(ArrayList<Medicine> lstMedicine) {
        this.lstMedicine = lstMedicine;
    }

    public double calculateTotalValue() {
        double total = 0;

        for (Medicine medicine : lstMedicine) {
            total += medicine.giaTriTonKho();
        }

        return total;
    }

    public void addMedicine(String name, int quantity, double price) {
        Medicine medicine = new Medicine(name, quantity, price);
        lstMedicine.add(medicine);
    }
}
