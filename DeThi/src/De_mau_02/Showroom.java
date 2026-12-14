package De_mau_02;

import java.util.ArrayList;

public class Showroom {

    public Showroom(String showroomName, ArrayList<Car> lstCar) {
        this.showroomName = showroomName;
        this.lstCar = lstCar;
    }

    private String showroomName;
    private ArrayList<Car> lstCar;

    public String getShowroomName() {
        return showroomName;
    }

    public void setShowroomName(String showroomName) {
        this.showroomName = showroomName;
    }

    public ArrayList<Car> getLstCar() {
        return lstCar;
    }

    public void setLstCar(ArrayList<Car> lstCar) {
        this.lstCar = lstCar;
    }

    public double tongToanBoGiaTri() {

        double tong = 0;

        for (Car car : lstCar) {
            tong += car.giaTriTonKho();
        }

        return tong;
    }

    public void addCar(String name, int quantity, double price) {
        Car car = new Car(name, quantity, price);
        lstCar.add(car);
    }
}
