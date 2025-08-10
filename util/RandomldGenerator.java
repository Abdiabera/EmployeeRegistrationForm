/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cit239spring2020AbdiAberaBrainMarcelo.util;

import java.security.SecureRandom;

/**
 *
 * @author marce
 */
public class RandomldGenerator {
    
    public static int generateId(){
        
        SecureRandom generator = new SecureRandom();
        
        //return the generated integer
        return generator.nextInt(10000);
    }
    
}
