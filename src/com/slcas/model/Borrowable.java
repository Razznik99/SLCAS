/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.slcas.model;

/**
 *
 * @author scj
 */
public interface Borrowable {
    void borrowItem(String userId);
    void returnItem();
    boolean isAvailable();
}
