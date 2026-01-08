package co.istad.generictype.oop;

import java.util.List;

public class School<T extends Person> {
    private List<T> dataset;

    public List<T> getDataset() {
        return dataset;
    }

    public void setDataset(List<T> dataset) {
        this.dataset = dataset;
    }
}
