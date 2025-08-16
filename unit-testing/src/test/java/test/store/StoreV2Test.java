/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test.store;

import com.mycompany.unit.testing.account.*;
import com.mycompany.unit.testing.store.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Shahd
 */

public class StoreV2Test {
    
    @Test
    void testBuy_ProductOutOfStock_ThrowsException() {
        // Arrange
        AccountManager mockAccountManager = mock(AccountManager.class);
        Store store = new StoreImpl(mockAccountManager);

        Product product = new Product();
        product.setQuantity(0);
        product.setPrice(50);

        Customer customer = new Customer();

        // Act
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            store.buy(product, customer);
        });
        
        // Assert
        assertEquals("Product out of stock", exception.getMessage());
        verify(mockAccountManager, never()).withdraw(any(), anyInt());
    }

    @Test
    void testBuy_ProductAvailableAndWithdrawSuccess() {
        // Arrange
        AccountManager mockAccountManager = mock(AccountManager.class);
        Store store = new StoreImpl(mockAccountManager);

        Product product = new Product();
        product.setQuantity(3);
        product.setPrice(100);

        Customer customer = new Customer();

        when(mockAccountManager.withdraw(customer, 100)).thenReturn("success");

        // Act
        store.buy(product, customer);

        // Assert
        assertEquals(2, product.getQuantity());
        verify(mockAccountManager).withdraw(customer, 100);
    }

    
    @Test
    void testBuy_WithdrawFails_ThrowsException() {
        // Arrange
        AccountManager mockAccountManager = mock(AccountManager.class);
        Store store = new StoreImpl(mockAccountManager);

        Product product = new Product();
        product.setQuantity(1);
        product.setPrice(80);

        Customer customer = new Customer();

        when(mockAccountManager.withdraw(customer, 80)).thenReturn("fail");

        // Act
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            store.buy(product, customer);
        });

        // Assert
        assertEquals("Payment failure: fail", exception.getMessage());
        assertEquals(1, product.getQuantity());
        verify(mockAccountManager).withdraw(customer, 80);
    }
}

