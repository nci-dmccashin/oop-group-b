/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExpiryTracker;

import foodinventory.FoodProduct;

/**
 *
 * @author danie
 */
public class FoodProductRemainingDays {
    public int daysRemaining;
    public FoodProduct foodItem;

    public FoodProductRemainingDays(int daysRemaining, FoodProduct foodItem) {
        this.daysRemaining = daysRemaining;
        this.foodItem = foodItem;
    }
    
}
