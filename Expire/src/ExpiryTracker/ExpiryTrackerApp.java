/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ExpiryTracker;

import java.util.ArrayList;
import java.util.Iterator;

import foodinventory.FoodProduct;

/**
 *
 * @author danie
 */
public class ExpiryTrackerApp {

    /**
     * @param args the command line arguments
     */
    // Temporary: food products array list until inventory manager is implemented
    protected ArrayList<FoodProduct> foodProducts = new ArrayList();
    protected ExpiryDateTrackerManager edtm;
    public ExpiryTrackerApp(ArrayList<FoodProduct> foodProducts) {
        this.foodProducts = foodProducts;
        // TODO code application logic here
        // Temporary: Create 6 food items
        for (int i = 0; i <= 3; i++) {
           foodProducts.add(new FoodProduct("Apple", "fruit", "02 12 2026", 2));
           foodProducts.add(new FoodProduct("Bread", "baked", "13 03 2026", 3));
        }
        
        this.edtm = new ExpiryDateTrackerManager(foodProducts);
    }
    
    // Pass along setVisible method to correct GUI
    public void setVisible(boolean isVisible) {
        edtm.expiryGUI.setVisible(isVisible);
    }
}
