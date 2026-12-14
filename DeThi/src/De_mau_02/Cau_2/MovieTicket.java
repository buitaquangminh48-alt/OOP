package De_mau_02.Cau_2;

import java.util.ArrayList;

public class MovieTicket implements IMovieTicket {
    @Override
    public String getTicketTitle() {
        return titleTicket;
    }

    @Override
    public String toString() {
        return "MovieTicket [titleTicket=" + titleTicket + ", lstActor=[" + getListActorName() + "], price=" + price
                + ", quantity="
                + quantity + "]";
    }

    @Override
    public String getListActorName() {
        StringBuilder names = new StringBuilder();

        for (int i = 0; i < lstActor.size(); i++) {
            if (i > 0) {
                names.append(", ");
            }
            names.append(lstActor.get(i).getName());
        }

        return names.toString();
    }

    public MovieTicket(String titleTicket, ArrayList<Actor> lstActor, double price, int quantity) {
        this.titleTicket = titleTicket;
        this.lstActor = lstActor;
        this.price = price;
        this.quantity = quantity;
    }

    private String titleTicket;
    private ArrayList<Actor> lstActor;
    private double price;
    private int quantity;

    public String getTitleTicket() {
        return titleTicket;
    }

    public void setTitleTicket(String titleTicket) {
        this.titleTicket = titleTicket;
    }

    public ArrayList<Actor> getLstActor() {
        return lstActor;
    }

    public void setLstActor(ArrayList<Actor> lstActor) {
        this.lstActor = lstActor;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

}
