/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test.account;

import com.mycompany.unit.testing.account.*;
import org.junit.jupiter.api.*;

/**
 *
 * @author Shahd
 */

public class AccountManagerTest {

    @Test
    void givenCustomerWithSufficientBalance_whenWithdrawGreaterThanZero_thenSucceed() {
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(1000);

        // Act
        String result = am.withdraw(customer, 500);

        // Assert
        Assertions.assertEquals("success", result);
        Assertions.assertEquals(500, customer.getBalance());
    }
    
    @Test
    void givenCustomerWithSufficientBalance_whenWithdrawLessThanZeroAndCreditAllowedAndTheLimitIsNotExceeded_thenSucceed() {
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(1000);
        customer.setCreditAllowed(true);
        customer.setMaxCredit(5000);

        // Act
        String result = am.withdraw(customer, 5000);

        // Assert
        Assertions.assertEquals("success", result);
        Assertions.assertEquals(-4000, customer.getBalance());
    }
    
    @Test
    void givenCustomerWithSufficientBalance_whenWithdrawLessThanZeroAndCreditAllowedAndTheLimitIsExceededButVip_thenSucceed() {
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(1000);
        customer.setCreditAllowed(true);
        customer.setMaxCredit(500);
        customer.setVip(true);

        // Act
        String result = am.withdraw(customer, 5000);

        // Assert
        Assertions.assertEquals("success", result);
        Assertions.assertEquals(-4000, customer.getBalance());
    }
    
    @Test
    void givenExeptionIfCustomerNotCreditAllowed() {
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(1000);
        customer.setCreditAllowed(false);
        

        // Act
        String result = am.withdraw(customer, 5000);

        // Assert
        Assertions.assertEquals("insufficient account balance", result);
        Assertions.assertEquals(1000, customer.getBalance());
    }
    
    @Test
    void givenExeptionIfCustomerCreditAllowedButTheLimitIsExceededAndNotVip() {
        // Arrange
        AccountManager am = new AccountManagerImpl();
        Customer customer = new Customer();
        customer.setBalance(1000);
        customer.setCreditAllowed(true);
        customer.setMaxCredit(100);
        customer.setVip(false);
        

        // Act
        String result = am.withdraw(customer, 5000);

        // Assert
        Assertions.assertEquals("maximum credit exceeded", result);
        Assertions.assertEquals(1000, customer.getBalance());
    }
    
}
